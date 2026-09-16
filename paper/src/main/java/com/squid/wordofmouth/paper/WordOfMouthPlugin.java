package com.squid.wordofmouth.paper;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityTransformEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class WordOfMouthPlugin extends JavaPlugin implements Listener {
	@Override
	public void onEnable() {
		getServer().getPluginManager().registerEvents(this, this);
		CureGossip.scheduleShareLoaded(this);
		getLogger().info("Word of Mouth ready: one cure, whole server discount");
	}

	@EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
	public void onCured(EntityTransformEvent event) {
		if (event.getTransformReason() != EntityTransformEvent.TransformReason.CURED) {
			return;
		}
		if (!(event.getTransformedEntity() instanceof Villager villager)) {
			return;
		}
		getServer().getScheduler().runTask(this, () -> CureGossip.grantToEveryone(villager));
	}

	@EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
	public void onEntitiesLoad(EntitiesLoadEvent event) {
		for (Entity entity : event.getEntities()) {
			if (entity instanceof Villager villager) {
				CureGossip.shareIfCured(villager);
			}
		}
	}

	@EventHandler(priority = EventPriority.MONITOR)
	public void onJoin(PlayerJoinEvent event) {
		CureGossip.scheduleShareLoaded(this);
	}
}
