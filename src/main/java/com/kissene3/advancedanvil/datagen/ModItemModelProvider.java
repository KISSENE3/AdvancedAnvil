package com.kissene3.advancedanvil.datagen;

import com.kissene3.advancedanvil.init.ModBlocks;
import com.kissene3.advancedanvil.init.ModMain;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

public class ModItemModelProvider extends ItemModelProvider {
	public ModItemModelProvider(@NotNull PackOutput output, @NotNull ExistingFileHelper exFileHelper) {
		super(output, ModMain.MOD_ID, exFileHelper);
	}
	
	@Override
	protected void registerModels() {
		withExistingParent(ModBlocks.ADVANCED_ANVIL.getId().getPath(), modLoc("block/advanced_anvil"));
	}
}