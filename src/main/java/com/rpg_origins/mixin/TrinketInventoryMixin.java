package com.rpg_origins.mixin;

import dev.emi.trinkets.api.TrinketInventory;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = TrinketInventory.class, remap = false)
public abstract class TrinketInventoryMixin {
	// Spell Engine and Bards read the first spell book slot without checking that it exists.
	@Inject(method = "getStack", at = @At("HEAD"), cancellable = true, remap = true)
	private void rpg_origins$emptyWhenSlotHidden(int slot, CallbackInfoReturnable<ItemStack> cir) {
		if (slot >= ((TrinketInventory) (Object) this).size()) {
			cir.setReturnValue(ItemStack.EMPTY);
		}
	}
}
