package com.kissene3.advancedanvil.init;

import com.kissene3.advancedanvil.block.AdvancedAnvilBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class ModBlocks {
	public static final DeferredRegister.Blocks BLOCKS =
			DeferredRegister.createBlocks(ModMain.MOD_ID);
	
	public static final DeferredBlock<AdvancedAnvilBlock> ADVANCED_ANVIL = registerBlock(
			AdvancedAnvilBlock.id,
			() -> new AdvancedAnvilBlock(Block.Properties.ofFullCopy(Blocks.ANVIL)
					.strength(60.0F, 1500.0F)
					.lightLevel(state -> 3)
					.noOcclusion()
					.mapColor(MapColor.TERRACOTTA_PURPLE)
			),
			new Item.Properties().fireResistant()
	);
	
	public static <T extends Block> @NotNull DeferredBlock<T> registerBlock(@NotNull String name, @NotNull Supplier<T> block, Item.@Nullable Properties properties) {
		DeferredBlock<T> toReturn = BLOCKS.register(name, block);
		registerBlockItem(name, toReturn, properties);
		return toReturn;
		
	}
	
	private static <T extends Block> void registerBlockItem(@NotNull String name, @NotNull DeferredBlock<T> block, Item.@Nullable Properties properties) {
		if (properties == null)
			properties = new Item.Properties();
		Item.@Nullable Properties finalProperties = properties;
		ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), finalProperties));
	}
	
	public static void register(@NotNull IEventBus eventBus) {
		BLOCKS.register(eventBus);
	}
}
