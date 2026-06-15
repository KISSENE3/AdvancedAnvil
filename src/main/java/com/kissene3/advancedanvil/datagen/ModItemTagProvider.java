package com.kissene3.advancedanvil.datagen;

import com.kissene3.advancedanvil.init.ModMain;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
	public ModItemTagProvider(@NotNull PackOutput output, @NotNull CompletableFuture<HolderLookup.Provider> lookupProvider, @NotNull CompletableFuture<TagLookup<Block>> blockTagLookup) {
		super(output, lookupProvider, blockTagLookup, ModMain.MOD_ID, null);
	}
	
	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
	}
}