package com.unease.projectilekb.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.ThrownEgg;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

@Mixin(ThrownEgg.class)
public abstract class MixinThrownEgg extends ThrowableItemProjectile {
	
	public MixinThrownEgg(EntityType<? extends ThrowableItemProjectile> entityType, LivingEntity livingEntity,
			Level level, ItemStack itemStack) {
		super(entityType, livingEntity, level, itemStack);
	}

	@SuppressWarnings("deprecation")
	@Inject(at = @At(value = "HEAD"), method = "onHitEntity")
	public void hitPlayerInject(EntityHitResult result, CallbackInfo ci) {

		/**
		 * Hurt player
		 */
		
		if (result.getEntity() instanceof Player) {
			result.getEntity().hurt(damageSources().thrown(this, this.getOwner()), 0.0000001F);
		}
	}
	
	@Redirect(at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"), method = "onHit")
	public int randomRedirect(RandomSource source, int i) {
		
		return 1; // Do not spawn chicken
	}
}
