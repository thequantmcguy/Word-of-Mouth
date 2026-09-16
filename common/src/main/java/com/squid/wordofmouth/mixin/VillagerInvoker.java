package com.squid.wordofmouth.mixin;

import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Villager.class)
public interface VillagerInvoker {
	@Invoker("resetSpecialPrices")
	void wordofmouth$resetSpecialPrices();

	@Invoker("updateSpecialPrices")
	void wordofmouth$updateSpecialPrices(Player player);

	@Invoker("resendOffersToTradingPlayer")
	void wordofmouth$resendOffersToTradingPlayer();
}
