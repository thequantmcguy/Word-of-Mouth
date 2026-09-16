package com.squid.wordofmouth.neoforge;

import com.squid.wordofmouth.CureGossip;
import com.squid.wordofmouth.PlayerRoster;
import com.squid.wordofmouth.WordOfMouth;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.villager.Villager;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@Mod(WordOfMouth.MOD_ID)
public class WordOfMouthNeoForge {
	public WordOfMouthNeoForge(IEventBus modEventBus) {
		NeoForge.EVENT_BUS.addListener(this::onServerStarted);
		NeoForge.EVENT_BUS.addListener(this::onPlayerLoggedIn);
		NeoForge.EVENT_BUS.addListener(this::onEntityJoin);
		WordOfMouth.LOGGER.info("Word of Mouth ready: one cure, whole server discount");
	}

	private void onServerStarted(ServerStartedEvent event) {
		CureGossip.harvestSeenPlayers(event.getServer());
		CureGossip.shareLoadedVillagers(event.getServer());
	}

	private void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer player)) {
			return;
		}
		MinecraftServer server = player.level().getServer();
		if (server == null) {
			return;
		}
		PlayerRoster.get(server).remember(player.getUUID());
		CureGossip.shareLoadedVillagers(server);
	}

	private void onEntityJoin(EntityJoinLevelEvent event) {
		if (event.getLevel().isClientSide()) {
			return;
		}
		if (event.getEntity() instanceof Villager villager && villager.isAlive()) {
			CureGossip.shareIfCured(villager);
		}
	}
}
