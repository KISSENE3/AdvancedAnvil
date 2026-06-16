package com.kissene3.advancedanvil.compat.emi;

import com.kissene3.advancedanvil.init.ModBlocks;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.VanillaEmiRecipeCategories;
import dev.emi.emi.api.stack.EmiStack;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("unused")
@EmiEntrypoint
public class AdvancedAnvilEmiPlugin implements EmiPlugin {
	
	@Override
	public void register(@NotNull EmiRegistry registry) {
		EmiStack advancedAnvil = EmiStack.of(ModBlocks.ADVANCED_ANVIL.get());
		
		registry.addWorkstation(VanillaEmiRecipeCategories.ANVIL_REPAIRING, advancedAnvil);
		
		registry.addEmiStack(advancedAnvil);
	}
}
