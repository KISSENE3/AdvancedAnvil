package com.kissene3.advancedanvil.compat.jei;

import com.kissene3.advancedanvil.block.AdvancedAnvilBlock;
import com.kissene3.advancedanvil.init.ModBlocks;
import com.kissene3.advancedanvil.init.ModMain;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@JeiPlugin
public class AdvancedAnvilJeiPlugin implements IModPlugin {
	
	@Override
	public @NotNull ResourceLocation getPluginUid() {
		return ResourceLocation.fromNamespaceAndPath(ModMain.MOD_ID, "jei_plugin");
	}
	
	@Override
	public void registerRecipeCatalysts(@NotNull IRecipeCatalystRegistration registration) {
		registration.addRecipeCatalyst(new ItemStack(ModBlocks.ADVANCED_ANVIL.get()), RecipeTypes.ANVIL);
	}
	
	@Override
	public void registerRecipes(@NotNull IRecipeRegistration registration) {
		registration.addIngredientInfo(
				new ItemStack(ModBlocks.ADVANCED_ANVIL.get()),
				VanillaTypes.ITEM_STACK,
				Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line1"),
				Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line2", ModMain.CONFIG.getServer().maxEnchantLevel.get()),
				Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line3"),
				Component.translatable("description." + ModMain.MOD_ID + "." + AdvancedAnvilBlock.id + ".line4")
		);
	}
}