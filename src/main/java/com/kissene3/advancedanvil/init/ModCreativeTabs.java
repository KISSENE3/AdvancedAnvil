package com.kissene3.advancedanvil.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
			DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ModMain.MOD_ID);
	
	@SuppressWarnings("unused")
	public static final Supplier<CreativeModeTab> ADVANCED_ANVIL_TAB = CREATIVE_MODE_TABS.register("advanced_anvil_tab",
			() -> CreativeModeTab.builder()
					.title(Component.translatable("itemGroup." + ModMain.MOD_ID + ".tab"))
					.icon(() -> new ItemStack(ModBlocks.ADVANCED_ANVIL.get()))
					.displayItems((parameters, output) ->
							output.accept(ModBlocks.ADVANCED_ANVIL.get()))
					.build());
}