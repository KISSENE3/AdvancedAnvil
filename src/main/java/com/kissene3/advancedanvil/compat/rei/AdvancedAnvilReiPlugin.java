package com.kissene3.advancedanvil.compat.rei;

import com.kissene3.advancedanvil.init.ModBlocks;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.forge.REIPluginClient;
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
}