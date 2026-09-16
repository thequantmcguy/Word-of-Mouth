package com.squid.wordofmouth;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.villager.Villager;

public final class FabricSetup {
	private FabricSetup() {
	}

	public static void init() {
		ServerLifecycleEvents.SERVER_STARTED.register(server -> {
			CureGossip.harvestSeenPlayers(server);
			CureGossip.shareLoadedVillagers(server);
		});

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayer player = handler.getPlayer();
			PlayerRoster.get(server).remember(player.getUUID());
			CureGossip.shareLoadedVillagers(server);
		});

		ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> {
			if (entity instanceof Villager villager && villager.isAlive()) {
				CureGossip.shareIfCured(villager);
			}
		});

		WordOfMouth.LOGGER.info("Word of Mouth ready: one cure, whole server discount");
	}
}
