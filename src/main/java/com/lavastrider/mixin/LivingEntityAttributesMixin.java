package com.lavastrider.mixin;

import com.lavastrider.ModAttributes;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public class LivingEntityAttributesMixin {
	@ModifyReturnValue(method = "createLivingAttributes", at = @At("RETURN"))
	private static AttributeSupplier.Builder lavaStrider$addAttributes(AttributeSupplier.Builder builder) {
		return builder.add(ModAttributes.LAVA_MOVEMENT_EFFICIENCY);
	}
}
