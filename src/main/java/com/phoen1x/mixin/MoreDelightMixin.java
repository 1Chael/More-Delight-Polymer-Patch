package com.phoen1x.mixin;

import com.axperty.moredelight.MoreDelight;
import com.phoen1x.impl.item.MoreDelightPolyBaseItem;
import eu.pb4.polymer.core.api.item.PolymerItem;
import net.minecraft.core.registries.BuiltInRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.phoen1x.impl.MoreDelightPatch.LOGGER;

@Mixin(MoreDelight.class)
public class MoreDelightMixin {
	@Inject(method = "onInitialize", at = @At("TAIL"))
	private void polymerifyItems(CallbackInfo ci) {
		int count = 0;
		for (var item : BuiltInRegistries.ITEM) {
			if (BuiltInRegistries.ITEM.getKey(item).getNamespace().equals(MoreDelight.MOD_ID)) {
				PolymerItem.registerOverlay(item, new MoreDelightPolyBaseItem(item));
				count++;
			}
		}
		LOGGER.info("Registered Polymer item overlays for {} More Delight items", count);
	}
}
