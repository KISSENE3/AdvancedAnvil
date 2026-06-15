package com.kissene3.advancedanvil.datagen;

import com.kissene3.advancedanvil.block.AdvancedAnvilBlock;
import com.kissene3.advancedanvil.init.ModBlocks;
import com.kissene3.advancedanvil.init.ModMain;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

public class ModBlockStateProvider extends BlockStateProvider {
	public ModBlockStateProvider(@NotNull PackOutput output, @NotNull ExistingFileHelper exFileHelper) {
		super(output, ModMain.MOD_ID, exFileHelper);
	}
	
	@Override
	protected void registerStatesAndModels() {
		var anvilModel = models().withExistingParent("block/advanced_anvil", ResourceLocation.withDefaultNamespace("block/anvil"))
				.texture("body", modLoc("block/advanced_anvil_body"))
				.texture("top", modLoc("block/advanced_anvil_top"));
		
		getVariantBuilder(ModBlocks.ADVANCED_ANVIL.get()).forAllStates(state -> {
			var facing = state.getValue(AdvancedAnvilBlock.FACING);
			int yRot = switch (facing) {
				case EAST -> 90;
				case SOUTH -> 180;
				case WEST -> 270;
				default -> 0;
			};
			return ConfiguredModel.builder().modelFile(anvilModel).rotationY(yRot).build();
		});
	}
}