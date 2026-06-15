package com.kissene3.advancedanvil.datagen;

import com.kissene3.advancedanvil.init.ModMain;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = ModMain.MOD_ID)
public class DataGenerators {
	
	@SubscribeEvent
	public static void gatherData(@NotNull GatherDataEvent event) {
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();
		CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
		
		generator.addProvider(event.includeServer(), new ModRecipeProvider(packOutput, lookupProvider));
		generator.addProvider(event.includeServer(), new ModLootTableProvider(packOutput, lookupProvider));
		
		ModBlockTagProvider blockTagProvider = generator.addProvider(event.includeServer(),
				new ModBlockTagProvider(packOutput, lookupProvider));
		generator.addProvider(event.includeServer(),
				new ModItemTagProvider(packOutput, lookupProvider, blockTagProvider.contentsGetter()));
		
		generator.addProvider(event.includeClient(), new ModBlockStateProvider(packOutput, event.getExistingFileHelper()));
		generator.addProvider(event.includeClient(), new ModItemModelProvider(packOutput, event.getExistingFileHelper()));
	}
}