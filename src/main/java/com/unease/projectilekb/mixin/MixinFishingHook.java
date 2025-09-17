package com.unease.projectilekb.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.phys.EntityHitResult;

@Mixin(FishingHook.class)
public abstract class MixinFishingHook {

	@SuppressWarnings("deprecation")
	@Inject(at = @At(value = "HEAD"), method = "onHitEntity")
	public void hitPlayerInject(EntityHitResult result, CallbackInfo ci) {
		
		/**
		 * Hurt player
		 */
		
		if(result.getEntity() instanceof Player) {
			result.getEntity().hurt(result.getEntity().damageSources().playerAttack((Player) result.getEntity()), 0.0000001F);
		}
	}
}
