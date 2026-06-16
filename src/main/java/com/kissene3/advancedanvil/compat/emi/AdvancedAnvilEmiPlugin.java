package com.kissene3.advancedanvil.compat.emi;

import com.kissene3.advancedanvil.block.AdvancedAnvilBlock;
import com.kissene3.advancedanvil.init.ModBlocks;
import com.kissene3.advancedanvil.init.ModMain;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiInfoRecipe;
import dev.emi.emi.api.recipe.VanillaEmiRecipeCategories;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@SuppressWarnings("unused")
@EmiEntrypoint
public class AdvancedAnvilEmiPlugin implements EmiPlugin {
	
	@Override
	public void register(@NotNull EmiRegistry registry) {
		EmiStack advancedAnvil = EmiStack.of(ModBlocks.ADVANCED_ANVIL.get());
		
		registry.addWorkstation(VanillaEmiRecipeCategories.ANVIL_REPAIRING, advancedAnvil);
		
		registry.addEmiStack(advancedAnvil);
		
		registry.addRecipe(new EmiInfoRecipe(
				List.of(advancedAnvil),
				List.of(
						Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line1"),
						Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line2", ModMain.CONFIG.getServer().maxEnchantLevel.get()),
						Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line3"),
						Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line4")
				),
				null
		));
	}
}
