package com.unease.projectilekb.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

@Mixin(Snowball.class)
public abstract class MixinSnowball extends ThrowableItemProjectile {

	public MixinSnowball(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
		super(entityType, level);
	}

	@SuppressWarnings("deprecation")
	@Inject(at = @At(value = "HEAD"), method = "onHitEntity")
	public void hitPlayerInject(EntityHitResult result, CallbackInfo ci) {

		if (this.getOwner() == null) {
			this.discard();
		}

		/**
		 * Hurt player
		 */

		if (result.getEntity() instanceof Player) {
			result.getEntity().hurt(damageSources().thrown(this, this.getOwner()), 0.0000001F);
		}
	}
}
