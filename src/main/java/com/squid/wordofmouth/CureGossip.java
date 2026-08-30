package com.squid.wordofmouth;

import com.squid.wordofmouth.mixin.VillagerInvoker;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.gossip.GossipContainer;
import net.minecraft.world.entity.ai.gossip.GossipType;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.storage.LevelResource;

public final class CureGossip {
	private CureGossip() {
	}

	public static boolean wasCured(Villager villager) {
		return villager.getGossips().getCountForType(GossipType.MAJOR_POSITIVE, value -> value > 0) > 0;
	}

	public static boolean alreadyHasCure(GossipContainer gossips, UUID playerId) {
		int major = gossips.getReputation(playerId, type -> type == GossipType.MAJOR_POSITIVE);
		return major >= GossipType.MAJOR_POSITIVE.max * GossipType.MAJOR_POSITIVE.weight;
	}

	public static void harvestSeenPlayers(MinecraftServer server) {
		PlayerRoster roster = PlayerRoster.get(server);
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			roster.remember(player.getUUID());
		}

		Path dir = server.getWorldPath(LevelResource.PLAYER_DATA_DIR);
		if (!Files.isDirectory(dir)) {
			return;
		}

		try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.dat")) {
			for (Path path : stream) {
				String fileName = path.getFileName().toString();
				String raw = fileName.substring(0, fileName.length() - 4);
				try {
					roster.remember(UUID.fromString(raw));
				} catch (IllegalArgumentException ignored) {
				}
			}
		} catch (IOException e) {
			WordOfMouthMod.LOGGER.warn("Word of Mouth could not read playerdata: {}", e.toString());
		}
	}

	public static void grantToEveryone(Villager villager) {
		if (villager.level() instanceof ServerLevel level && level.getServer() != null) {
			harvestSeenPlayers(level.getServer());
		}
		share(villager, true);
	}

	public static void shareIfCured(Villager villager) {
		share(villager, false);
	}

	public static void shareLoadedVillagers(MinecraftServer server) {
		for (ServerLevel level : server.getAllLevels()) {
			for (Villager villager : level.getEntities(EntityTypes.VILLAGER, Villager::isAlive)) {
				shareIfCured(villager);
			}
		}
	}

	private static void share(Villager villager, boolean grantEvenIfUncured) {
		if (!villager.isAlive()) {
			return;
		}
		if (!(villager.level() instanceof ServerLevel level)) {
			return;
		}
		MinecraftServer server = level.getServer();
		if (server == null) {
			return;
		}

		GossipContainer gossips = villager.getGossips();
		if (!grantEvenIfUncured && !wasCured(villager)) {
			return;
		}

		Set<UUID> targets = new HashSet<>(PlayerRoster.get(server).players());
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			targets.add(player.getUUID());
		}
		if (targets.isEmpty()) {
			return;
		}

		boolean changed = false;
		for (UUID playerId : targets) {
			if (alreadyHasCure(gossips, playerId)) {
				continue;
			}
			gossips.add(playerId, GossipType.MAJOR_POSITIVE, GossipType.MAJOR_POSITIVE.max);
			gossips.add(playerId, GossipType.MINOR_POSITIVE, GossipType.MINOR_POSITIVE.max);
			changed = true;
		}

		if (!changed) {
			return;
		}

		ChunkAccess chunk = level.getChunk(villager.blockPosition());
		chunk.markUnsaved();
		refreshOpenTrades(villager);
	}

	private static void refreshOpenTrades(Villager villager) {
		Player trader = villager.getTradingPlayer();
		if (trader == null) {
			return;
		}

		VillagerInvoker access = (VillagerInvoker) villager;
		access.wordofmouth$resetSpecialPrices();
		access.wordofmouth$updateSpecialPrices(trader);
		access.wordofmouth$resendOffersToTradingPlayer();
	}
}
