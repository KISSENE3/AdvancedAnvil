package com.kissene3.advancedanvil.util;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.jetbrains.annotations.NotNull;

public class AnvilCalculator {
	public static int calculateItemEnchantmentWeight(@NotNull ItemStack stack) {
		if (stack.isEmpty())
			return 0;
		
		boolean isEnchantedBook = stack.is(Items.ENCHANTED_BOOK);
		
		ItemEnchantments enchantments = isEnchantedBook
				? stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY)
				: stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
		
		if (enchantments.isEmpty())
			return 0;
		
		int totalWeight = 0;
		
		for (Holder<Enchantment> enchantmentHolder : enchantments.keySet()) {
			int level = enchantments.getLevel(enchantmentHolder);
			Enchantment enchant = enchantmentHolder.value();
			
			int anvilCostMultiplier = getAnvilCostMultiplier(enchant, isEnchantedBook);
			
			totalWeight += level * anvilCostMultiplier;
		}
		
		return totalWeight;
	}
	
	private static int getAnvilCostMultiplier(@NotNull Enchantment enchant, boolean isEnchantedBook) {
		int anvilCostMultiplier = enchant.definition().anvilCost();
		if (isEnchantedBook) {
			anvilCostMultiplier = Math.max(1, anvilCostMultiplier / 2);
		}
		return anvilCostMultiplier;
	}
}
