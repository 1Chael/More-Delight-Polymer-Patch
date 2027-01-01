package com.phoen1x.mixin;

import eu.pb4.polymer.core.api.block.PolymerBlockUtils;
import eu.pb4.polymer.core.api.item.PolymerCreativeModeTabUtils;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.axperty.delightlib.api.DelightAddon")
public class DelightAddonMixin {
	@Redirect(method = "build", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Registry;register(Lnet/minecraft/core/Registry;Lnet/minecraft/resources/Identifier;Ljava/lang/Object;)Ljava/lang/Object;"))
	@SuppressWarnings({"unchecked", "rawtypes"})
	private static Object polymerify(Registry registry, Identifier id, Object entry) {
		if (entry instanceof CreativeModeTab tab) {
			PolymerCreativeModeTabUtils.registerPolymerCreativeModeTab(id, tab);
			return tab;
		}
		Object registered = Registry.register(registry, id, entry);
		if (entry instanceof BlockEntityType<?> type) {
			PolymerBlockUtils.registerBlockEntity(type);
		}
		return registered;
	}
}
