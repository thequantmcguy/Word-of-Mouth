package com.squid.wordofmouth.paper;

import com.destroystokyo.paper.entity.villager.Reputation;
import com.destroystokyo.paper.entity.villager.ReputationType;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.plugin.java.JavaPlugin;

public final class CureGossip {
	private static final int MAJOR_POSITIVE_MAX = 100;
	private static final int MINOR_POSITIVE_MAX = 200;

	private CureGossip() {
	}

	public static boolean wasCured(Villager villager) {
		for (Reputation reputation : villager.getReputations().values()) {
			if (reputation.getReputation(ReputationType.MAJOR_POSITIVE) > 0) {
				return true;
			}
		}
		return false;
	}

	public static boolean alreadyHasCure(Villager villager, UUID playerId) {
		Reputation reputation = villager.getReputation(playerId);
		return reputation != null && reputation.getReputation(ReputationType.MAJOR_POSITIVE) >= MAJOR_POSITIVE_MAX;
	}

	public static void grantToEveryone(Villager villager) {
		share(villager, true);
	}

	public static void shareIfCured(Villager villager) {
		share(villager, false);
	}

	public static void shareLoadedVillagers() {
		for (World world : Bukkit.getWorlds()) {
			for (Villager villager : world.getEntitiesByClass(Villager.class)) {
				shareIfCured(villager);
			}
		}
	}

	private static void share(Villager villager, boolean grantEvenIfUncured) {
		if (!villager.isValid() || villager.isDead()) {
			return;
		}
		if (!grantEvenIfUncured && !wasCured(villager)) {
			return;
		}

		Set<UUID> targets = new HashSet<>();
		for (OfflinePlayer player : Bukkit.getOfflinePlayers()) {
			targets.add(player.getUniqueId());
		}
		for (Player player : Bukkit.getOnlinePlayers()) {
			targets.add(player.getUniqueId());
		}
		if (targets.isEmpty()) {
			return;
		}

		boolean changed = false;
		for (UUID playerId : targets) {
			if (alreadyHasCure(villager, playerId)) {
				continue;
			}
			applyCure(villager, playerId);
			changed = true;
		}

		if (changed) {
			refreshOpenTrades(villager);
		}
	}

	private static void applyCure(Villager villager, UUID playerId) {
		Reputation reputation = villager.getReputation(playerId);
		if (reputation == null) {
			reputation = new Reputation();
		}
		reputation.setReputation(ReputationType.MAJOR_POSITIVE, MAJOR_POSITIVE_MAX);
		reputation.setReputation(ReputationType.MINOR_POSITIVE, MINOR_POSITIVE_MAX);
		villager.setReputation(playerId, reputation);
	}

	private static void refreshOpenTrades(Villager villager) {
		HumanEntity trader = villager.getTrader();
		if (trader instanceof Player player) {
			player.openMerchant(villager, true);
		}
	}

	public static void scheduleShareLoaded(JavaPlugin plugin) {
		plugin.getServer().getScheduler().runTask(plugin, CureGossip::shareLoadedVillagers);
	}
}
