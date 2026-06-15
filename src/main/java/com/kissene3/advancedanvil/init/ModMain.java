package com.kissene3.advancedanvil.init;

import com.kissene3.advancedanvil.client.AdvancedAnvilScreen;
import com.kissene3.advancedanvil.util.AnvilRenamePayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import org.jetbrains.annotations.NotNull;

@Mod(ModMain.MOD_ID)
public class ModMain {
	@SuppressWarnings("SpellCheckingInspection")
	public static final String MOD_ID = "advancedanvil";
	
	public static final ModConfig CONFIG = new ModConfig();
	
	public ModMain(@NotNull IEventBus modEventBus, @NotNull ModContainer modContainer) {
		ModBlocks.register(modEventBus);
		ModItems.register(modEventBus);
		ModMenuTypes.register(modEventBus);
		ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
		
		modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.SERVER, CONFIG.getServerSpec());
		
		modEventBus.addListener(this::registerScreens);
		modEventBus.addListener(this::registerNetwork);
	}
	
	private void registerScreens(@NotNull RegisterMenuScreensEvent event) {
		event.register(ModMenuTypes.ADVANCED_ANVIL_MENU.get(), AdvancedAnvilScreen::new);
	}
	
	private void registerNetwork(final @NotNull RegisterPayloadHandlersEvent event) {
		final var registrar = event.registrar(MOD_ID).versioned("1.0.0");
		
		registrar.playToServer(
				AnvilRenamePayload.TYPE,
				AnvilRenamePayload.CODEC,
				AnvilRenamePayload::handle
		);
	}
}
