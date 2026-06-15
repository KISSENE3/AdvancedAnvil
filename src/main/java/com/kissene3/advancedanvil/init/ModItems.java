package com.kissene3.advancedanvil.init;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class ModItems {
	public static final DeferredRegister.Items ITEMS =
			DeferredRegister.createItems(ModMain.MOD_ID);
	
	@SuppressWarnings("unused")
	public static <T extends Item> @NotNull DeferredItem<T> registerItem(String name, Supplier<T> itemSupplier) {
		return ITEMS.register(name, itemSupplier);
	}
	
	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}
}
