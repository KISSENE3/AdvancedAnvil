package com.kissene3.advancedanvil.datagen;

import com.kissene3.advancedanvil.init.ModBlocks;
import com.kissene3.advancedanvil.init.ModMain;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
	public ModBlockTagProvider(@NotNull PackOutput output, @NotNull CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, ModMain.MOD_ID, null);
	}
	
	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
				.add(ModBlocks.ADVANCED_ANVIL.get());
		
		this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
				.add(ModBlocks.ADVANCED_ANVIL.get());
	}
}