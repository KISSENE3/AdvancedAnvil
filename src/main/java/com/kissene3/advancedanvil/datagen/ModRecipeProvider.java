package com.kissene3.advancedanvil.datagen;

import com.kissene3.advancedanvil.init.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
	public ModRecipeProvider(@NotNull PackOutput output, @NotNull CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider);
	}
	
	@Override
	protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
		TagKey<Item> obsidianTag = ItemTags.create(
				ResourceLocation.fromNamespaceAndPath("c", "obsidian")
		);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ADVANCED_ANVIL.get())
				.pattern("NNN")
				.pattern("BSB")
				.pattern("OOO")
				.define('N', Items.NETHERITE_BLOCK)
				.define('S', Items.NETHER_STAR)
				.define('B', Items.BLAZE_POWDER)
				.define('O', obsidianTag)
				.unlockedBy("has_nether_star", has(Items.NETHER_STAR))
				.save(recipeOutput);
	}
}