package com.kissene3.advancedanvil.compat.rei;

import com.kissene3.advancedanvil.block.AdvancedAnvilBlock;
import com.kissene3.advancedanvil.init.ModBlocks;
import com.kissene3.advancedanvil.init.ModMain;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.forge.REIPluginClient;
import me.shedaniel.rei.plugin.common.displays.DefaultInformationDisplay;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("unused")
@REIPluginClient
public class AdvancedAnvilReiPlugin implements REIClientPlugin {
	
	@Override
	public void registerCategories(@NotNull CategoryRegistry registry) {
		registry.addWorkstations(
				CategoryIdentifier.of("minecraft", "plugins/anvil"),
				EntryStacks.of(ModBlocks.ADVANCED_ANVIL.get())
		);
	}
	
	@Override
	public void registerDisplays(@NotNull DisplayRegistry registry) {
		DefaultInformationDisplay infoDisplay = DefaultInformationDisplay.createFromEntries(
				EntryIngredients.of(ModBlocks.ADVANCED_ANVIL.get()),
				Component.translatable("block." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id)
		);
		
		infoDisplay.lines(
				Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line1"),
				Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line2", ModMain.CONFIG.getServer().maxEnchantLevel.get()),
				Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line3"),
				Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line4")
		);
		
		registry.add(infoDisplay);
	}
}