package com.squid.wordofmouth;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public final class PlayerRoster extends SavedData {
	public static final Codec<PlayerRoster> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			UUIDUtil.CODEC_SET.optionalFieldOf("players", Set.of()).forGetter(roster -> Set.copyOf(roster.players))
	).apply(instance, PlayerRoster::fromCodec));

	public static final SavedDataType<PlayerRoster> TYPE = new SavedDataType<>(
			WordOfMouthMod.id("players"),
			PlayerRoster::new,
			CODEC,
			null
	);

	private final Set<UUID> players = new HashSet<>();

	public PlayerRoster() {
	}

	private static PlayerRoster fromCodec(Set<UUID> players) {
		PlayerRoster roster = new PlayerRoster();
		roster.players.addAll(players);
		return roster;
	}

	public static PlayerRoster get(MinecraftServer server) {
		return server.overworld().getDataStorage().computeIfAbsent(TYPE);
	}

	public Set<UUID> players() {
		return players;
	}

	public void remember(UUID playerId) {
		if (players.add(playerId)) {
			setDirty();
		}
	}
}
