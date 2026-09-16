package com.squid.wordofmouth.mixin;

import com.squid.wordofmouth.CureGossip;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.zombie.ZombieVillager;
import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ZombieVillager.class)
public class ZombieVillagerMixin {
	// AfterConversion callback. Covers the curer logging off mid-conversion,
	// when vanilla never fires the reputation event.
	@Inject(method = "lambda$finishConversion$0", at = @At("RETURN"))
	private void wordofmouth$afterConversion(ServerLevel level, Villager villager, CallbackInfo ci) {
		CureGossip.grantToEveryone(villager);
	}
}
