package com.kissene3.advancedanvil.init;

import com.kissene3.advancedanvil.menu.AdvancedAnvilMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;


public class ModMenuTypes {
	public static final DeferredRegister<MenuType<?>> MENUS =
			DeferredRegister.create(Registries.MENU, ModMain.MOD_ID);
	
	public static final DeferredHolder<MenuType<?>, MenuType<AdvancedAnvilMenu>> ADVANCED_ANVIL_MENU =
			registerMenu(AdvancedAnvilMenu.id, AdvancedAnvilMenu::new);
	
	@SuppressWarnings("SameParameterValue")
	private static <T extends AbstractContainerMenu> @NotNull DeferredHolder<MenuType<?>, MenuType<T>> registerMenu(
			String name,
			IContainerFactory<T> factory
	) {
		return MENUS.register(name, () -> IMenuTypeExtension.create(factory));
	}
	
	public static void register(IEventBus eventBus) {
		MENUS.register(eventBus);
	}
}
