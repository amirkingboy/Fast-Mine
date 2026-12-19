package com.amir.fastmine.mixin;

import com.amir.fastmine.FastMine;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {

	@Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
	private void fastmine$boostBreakingSpeed(BlockState block, CallbackInfoReturnable<Float> cir) {
		if (FastMine.appliesTo(block)) {
			cir.setReturnValue(cir.getReturnValueF() * FastMine.MULTIPLIER);
		}
	}
}
