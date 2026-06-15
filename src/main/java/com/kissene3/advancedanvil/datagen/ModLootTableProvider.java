package com.kissene3.advancedanvil.datagen;

import com.kissene3.advancedanvil.init.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.packs.VanillaBlockLoot;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends LootTableProvider {
	public ModLootTableProvider(@NotNull PackOutput output, @NotNull CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, Set.of(), List.of(
				new LootTableProvider.SubProviderEntry(ModBlockLoot::new, LootContextParamSets.BLOCK)
		), lookupProvider);
	}
	
	private static class ModBlockLoot extends VanillaBlockLoot {
		protected ModBlockLoot(@NotNull HolderLookup.Provider provider) {
			super(provider);
		}
		
		@Override
		protected void generate() {
			this.dropSelf(ModBlocks.ADVANCED_ANVIL.get());
		}
		
		@Contract(" -> new")
		@Override
		protected @NotNull @Unmodifiable Iterable<Block> getKnownBlocks() {
			return List.of(ModBlocks.ADVANCED_ANVIL.get());
		}
	}
}