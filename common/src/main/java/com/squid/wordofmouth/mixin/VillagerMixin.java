package com.squid.wordofmouth.mixin;

import com.squid.wordofmouth.CureGossip;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.village.ReputationEventType;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Villager.class)
public class VillagerMixin {
	@Inject(method = "onReputationEventFrom", at = @At("RETURN"))
	private void wordofmouth$afterCureGossip(ReputationEventType type, Entity from, CallbackInfo ci) {
		if (type != ReputationEventType.ZOMBIE_VILLAGER_CURED) {
			return;
		}
		CureGossip.grantToEveryone((Villager) (Object) this);
	}

	@Inject(method = "readAdditionalSaveData", at = @At("RETURN"))
	private void wordofmouth$afterLoad(ValueInput input, CallbackInfo ci) {
		CureGossip.shareIfCured((Villager) (Object) this);
	}
}
