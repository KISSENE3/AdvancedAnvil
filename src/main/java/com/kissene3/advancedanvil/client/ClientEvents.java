package com.kissene3.advancedanvil.client;

import com.kissene3.advancedanvil.init.ModMain;
import com.kissene3.advancedanvil.menu.AdvancedAnvilMenu;
import com.kissene3.advancedanvil.util.AnvilCalculator;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@EventBusSubscriber(modid = ModMain.MOD_ID)
public class ClientEvents {
	
	@SubscribeEvent
	public static void onItemTooltip(@NotNull ItemTooltipEvent event) {
		Player player = event.getEntity();
		
		if (player != null && player.containerMenu instanceof AdvancedAnvilMenu) {
			ItemStack stack = event.getItemStack();
			
			int weight = AnvilCalculator.calculateItemEnchantmentWeight(stack);
			
			if (weight > 0) {
				List<Component> tooltip = event.getToolTip();
				
				tooltip.add(Component.empty());
				
				Component weightComponent = Component.translatable(
						"tooltip." + ModMain.MOD_ID + ".anvil_weight.weight", weight
				).withStyle(ChatFormatting.GREEN);
				
				tooltip.add(Component.translatable(
						"tooltip." + ModMain.MOD_ID + ".anvil_weight", weightComponent
				).withStyle(ChatFormatting.GRAY));
			}
		}
	}
}
