package com.lavastrider.mixin;

import com.lavastrider.ModAttributes;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityLavaTravelMixin {
	@Shadow
	protected abstract boolean isInShallowFluid(TagKey<Fluid> fluidTag);

	@Invoker("jumpOutOfFluid")
	protected abstract void lavaStrider$invokeJumpOutOfFluid(double oldY);

	@Inject(method = "travelInLava", at = @At("HEAD"), cancellable = true)
	private void lavaStrider$applyLavaMovementEfficiency(
		Vec3 input,
		double baseGravity,
		boolean isFalling,
		double oldY,
		CallbackInfo ci
	) {
		LivingEntity self = (LivingEntity) (Object) this;
		float lavaWalker = (float) self.getAttributeValue(ModAttributes.LAVA_MOVEMENT_EFFICIENCY);
		if (lavaWalker <= 0.0F) {
			return;
		}

		if (!self.onGround()) {
			lavaWalker *= 0.5F;
		}

		// Mirror Depth Strider: blend lava's sticky defaults toward land-like movement.
		float slowDown = 0.5F;
		float speed = 0.02F;
		slowDown += (0.54600006F - slowDown) * lavaWalker;
		speed += (self.getSpeed() - speed) * lavaWalker;

		self.moveRelative(speed, input);
		self.move(MoverType.SELF, self.getDeltaMovement());

		if (this.isInShallowFluid(FluidTags.LAVA)) {
			self.setDeltaMovement(self.getDeltaMovement().multiply(slowDown, 0.8F, slowDown));
			self.setDeltaMovement(self.getFluidFallingAdjustedMovement(baseGravity, isFalling, self.getDeltaMovement()));
		} else {
			self.setDeltaMovement(self.getDeltaMovement().scale(slowDown));
		}

		if (baseGravity != 0.0) {
			self.setDeltaMovement(self.getDeltaMovement().add(0.0, -baseGravity / 4.0, 0.0));
		}

		this.lavaStrider$invokeJumpOutOfFluid(oldY);
		ci.cancel();
	}
}
