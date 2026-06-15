package com.kissene3.advancedanvil.menu;

import com.kissene3.advancedanvil.block.AdvancedAnvilBlock;
import com.kissene3.advancedanvil.init.ModBlocks;
import com.kissene3.advancedanvil.init.ModMain;
import com.kissene3.advancedanvil.init.ModMenuTypes;
import com.kissene3.advancedanvil.util.XPConverter;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.jetbrains.annotations.NotNull;

public class AdvancedAnvilMenu extends AbstractContainerMenu {
	public static final String id = AdvancedAnvilBlock.id + "_menu";
	
	private final Container inputSlots = new SimpleContainer(2) {
		@Override
		public void setChanged() {
			super.setChanged();
			AdvancedAnvilMenu.this.slotsChanged(this);
		}
	};
	private final Container resultSlots = new SimpleContainer(1);
	
	private final ContainerLevelAccess access;
	private final DataSlot cost = DataSlot.standalone();
	
	private ItemStack leftRemainder = ItemStack.EMPTY;
	private ItemStack rightRemainder = ItemStack.EMPTY;
	private String itemName = "";
	
	@SuppressWarnings("unused")
	public AdvancedAnvilMenu(int containerId, Inventory playerInventory) {
		this(containerId, playerInventory, ContainerLevelAccess.NULL);
	}
	
	@SuppressWarnings("unused")
	public AdvancedAnvilMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf buf) {
		this(containerId, playerInventory, ContainerLevelAccess.NULL);
	}
	
	public AdvancedAnvilMenu(int containerId, Inventory playerInventory, ContainerLevelAccess access) {
		super(ModMenuTypes.ADVANCED_ANVIL_MENU.get(), containerId);
		this.access = access;
		this.addDataSlot(this.cost);
		
		this.addSlot(new Slot(this.inputSlots, 0, 27, 47));  // Left
		this.addSlot(new Slot(this.inputSlots, 1, 76, 47));  // Right
		this.addSlot(new Slot(this.resultSlots, 0, 134, 47) {
			@Override
			public boolean mayPlace(@NotNull ItemStack stack) { return false; }
			
			@Override
			public void onTake(@NotNull Player player, @NotNull ItemStack stack) {
				AdvancedAnvilMenu.this.onTakeResult(player, stack);
			}
		});
		
		for (int row = 0; row < 3; ++row) {
			for (int col = 0; col < 9; ++col) {
				this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
			}
		}
		
		for (int col = 0; col < 9; ++col) {
			this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
		}
	}
	
	public int getCost() {
		return this.cost.get();
	}
	
	@Override
	public void slotsChanged(@NotNull Container container) {
		super.slotsChanged(container);
		if (container == this.inputSlots) {
			this.updateResult();
		}
	}
	
	private void updateResult() {
		ItemStack left = this.inputSlots.getItem(0);
		
		if (left.isEmpty()) {
			this.clearOutputs();
			return;
		}
		
		ItemStack right = this.inputSlots.getItem(1);
		ItemStack resultStack = left.copy();
		
		String currentItemName = left.getHoverName().getString();
		
		boolean isExplicitReset = this.itemName.isEmpty() && left.get(DataComponents.CUSTOM_NAME) != null;
		boolean isRenaming = !this.itemName.isEmpty() && !this.itemName.equalsIgnoreCase(currentItemName);
		
		int totalAnvilCost = 0;
		boolean madeChanges = false;
		int repairCounter = 0;
		
		boolean hasLeftScrap = false;
		boolean hasRightScrap = false;
		ItemEnchantments.Mutable leftScrap = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		ItemEnchantments.Mutable rightScrap = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		
		if (!right.isEmpty()) {
			// RULE 1: If left is Enchanted Book also right must be an Enchanted Book.
			if (left.is(Items.ENCHANTED_BOOK) && !right.is(Items.ENCHANTED_BOOK)) {
				this.clearOutputs();
				return;
			}
			
			boolean isRightBook = right.is(Items.ENCHANTED_BOOK);
			boolean isValidRepairMaterial = left.getItem().isValidRepairItem(left, right);
			
			boolean allowAnyItem = ModMain.CONFIG.getServerSpec().isLoaded() && ModMain.CONFIG.getServer().allowEnchantAnyItem.get();
			boolean ignoreIncompatibilities = ModMain.CONFIG.getServerSpec().isLoaded() && ModMain.CONFIG.getServer().ignoreIncompatibilities.get();
			int maxAllowedLevel = ModMain.CONFIG.getServerSpec().isLoaded() ? ModMain.CONFIG.getServer().maxEnchantLevel.get() : 255;
			
			if (!allowAnyItem && !left.is(Items.ENCHANTED_BOOK) && !isRightBook && !left.is(right.getItem()) && !isValidRepairMaterial) {
				ItemEnchantments checkEnchants = right.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
				
				if (!checkEnchants.isEmpty()) {
					boolean hasSupported = false;
					for (@SuppressWarnings("SpellCheckingInspection") Holder<Enchantment> ench : checkEnchants.keySet()) {
						if (left.is(ench.value().definition().supportedItems())) {
							hasSupported = true;
							break;
						}
					}
					if (!hasSupported) {
						this.clearOutputs();
						return;
					}
				}
			}
			
			ItemEnchantments leftEnchants = left.is(Items.ENCHANTED_BOOK)
					? left.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY)
					: left.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
			
			ItemEnchantments rightEnchants = isRightBook
					? right.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY)
					: right.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
			
			ItemEnchantments.Mutable newEnchants = new ItemEnchantments.Mutable(leftEnchants);
			
			for (Holder<Enchantment> rightEnchantHolder : rightEnchants.keySet()) {
				if (rightEnchantHolder == null) continue;
				
				Enchantment rightEnchant = rightEnchantHolder.value();
				int rightLevel = rightEnchants.getLevel(rightEnchantHolder);
				int leftLevel = leftEnchants.getLevel(rightEnchantHolder);
				
				if (!allowAnyItem && !resultStack.is(rightEnchant.definition().supportedItems()) && !left.is(Items.ENCHANTED_BOOK)) {
					rightScrap.set(rightEnchantHolder, rightLevel);
					continue;
				}
				
				if (!ignoreIncompatibilities) {
					boolean hasConflict = false;
					for (Holder<Enchantment> currentEnchantHolder : newEnchants.keySet()) {
						if (!currentEnchantHolder.equals(rightEnchantHolder) && !Enchantment.areCompatible(rightEnchantHolder, currentEnchantHolder)) {
							hasConflict = true;
							break;
						}
					}
					if (hasConflict) {
						rightScrap.set(rightEnchantHolder, rightLevel);
						continue;
					}
				}
				
				int finalLevel = leftLevel;
				
				if (leftLevel > 0) {
					if (leftLevel == rightLevel) {
						int upgraded = leftLevel + 1;
						if (upgraded <= maxAllowedLevel) {
							finalLevel = upgraded;
						} else {
							rightScrap.set(rightEnchantHolder, rightLevel);
						}
					} else if (rightLevel > leftLevel) {
						finalLevel = rightLevel;
						leftScrap.set(rightEnchantHolder, leftLevel);
					} else {
						// RULE 2: left wins, it doesn't count as unlocking change
						rightScrap.set(rightEnchantHolder, rightLevel);
					}
				} else {
					finalLevel = rightLevel;
				}
				
				if (finalLevel > 0 && finalLevel != leftLevel) {
					newEnchants.set(rightEnchantHolder, finalLevel);
					madeChanges = true;
					
					int multiplier = rightEnchant.definition().anvilCost();
					if (isRightBook) {
						multiplier = Math.max(1, multiplier / 2);
					}
					totalAnvilCost += finalLevel * multiplier;
				}
			}
			
			// Applying modified enchantments to the result
			if (madeChanges) {
				if (resultStack.is(Items.ENCHANTED_BOOK)) {
					resultStack.set(DataComponents.STORED_ENCHANTMENTS, newEnchants.toImmutable());
				} else {
					resultStack.set(DataComponents.ENCHANTMENTS, newEnchants.toImmutable());
				}
			}
			
			// Repairing duplicate item
			if (resultStack.isDamageableItem() && left.is(right.getItem())) {
				int leftDamage = left.getDamageValue();
				int rightDamage = right.getDamageValue();
				int maxDamage = resultStack.getMaxDamage();
				
				int repairAmount = maxDamage - rightDamage + (int)(maxDamage * 0.12F);
				resultStack.setDamageValue(Math.max(0, leftDamage - repairAmount));
				
				if (leftDamage > 0) {
					totalAnvilCost += 2;
					madeChanges = true;
				}
			}
			
			// Repair through material
			if (resultStack.isDamageableItem() && isValidRepairMaterial) {
				int leftDamage = left.getDamageValue();
				int maxDamage = resultStack.getMaxDamage();
				
				while (leftDamage > 0 && repairCounter < right.getCount()) {
					int repairAmount = maxDamage / 4;
					leftDamage -= repairAmount;
					repairCounter++;
				}
				
				resultStack.setDamageValue(Math.max(0, leftDamage));
				
				if (repairCounter > 0) {
					totalAnvilCost += repairCounter;
					madeChanges = true;
				}
			}
			
			hasLeftScrap = !leftScrap.toImmutable().equals(ItemEnchantments.EMPTY);
			hasRightScrap = !rightScrap.toImmutable().equals(ItemEnchantments.EMPTY);
		} else {
			this.leftRemainder = ItemStack.EMPTY;
			this.rightRemainder = ItemStack.EMPTY;
		}
		
		String nativeDescription = left.getItem().getDescription().getString();
		
		if (this.itemName.isEmpty() || this.itemName.equalsIgnoreCase(nativeDescription)) {
			resultStack.remove(DataComponents.CUSTOM_NAME);
		} else if (isRenaming) {
			resultStack.set(DataComponents.CUSTOM_NAME, Component.literal(this.itemName));
		}
		
		if (!madeChanges && !isRenaming && !isExplicitReset && right.isEmpty()) {
			resultStack.set(DataComponents.REPAIR_COST, 0);
			this.cost.set(0);
			this.resultSlots.setItem(0, resultStack);
			this.broadcastChanges();
			return;
		}
		
		resultStack.set(DataComponents.REPAIR_COST, 0);
		
		if (!right.isEmpty()) {
			if (hasLeftScrap) {
				ItemStack scrapBook = new ItemStack(Items.ENCHANTED_BOOK);
				scrapBook.set(DataComponents.STORED_ENCHANTMENTS, leftScrap.toImmutable());
				this.leftRemainder = scrapBook;
			} else {
				this.leftRemainder = ItemStack.EMPTY;
			}
			
			if (hasRightScrap) {
				ItemStack scrapBook = new ItemStack(Items.ENCHANTED_BOOK);
				scrapBook.set(DataComponents.STORED_ENCHANTMENTS, rightScrap.toImmutable());
				this.rightRemainder = scrapBook;
			} else {
				int itemsToConsume = (repairCounter > 0) ? repairCounter : 1;
				if (right.getCount() > itemsToConsume) {
					ItemStack shrunkRight = right.copy();
					shrunkRight.setCount(right.getCount() - itemsToConsume);
					this.rightRemainder = shrunkRight;
				} else {
					this.rightRemainder = ItemStack.EMPTY;
				}
			}
		}
		
		this.cost.set(madeChanges ? Math.max(1, totalAnvilCost) : 0);
		this.resultSlots.setItem(0, resultStack);
		this.broadcastChanges();
	}
	
	private void clearOutputs() {
		this.resultSlots.setItem(0, ItemStack.EMPTY);
		this.cost.set(0);
		this.leftRemainder = ItemStack.EMPTY;
		this.rightRemainder = ItemStack.EMPTY;
	}
	
	@SuppressWarnings("unused")
	private void onTakeResult(@NotNull Player player, @NotNull ItemStack stack) {
		if (player.level().isClientSide)
			return;
		
		if (!player.getAbilities().instabuild) {
			int levelCost = this.cost.get();
			
			int xpToDeduct = XPConverter.getXpNeededForLevel(levelCost);
			
			player.giveExperiencePoints(-xpToDeduct);
		}
		
		ItemStack finalLeft = this.leftRemainder.isEmpty() ? ItemStack.EMPTY : this.leftRemainder.copy();
		ItemStack finalRight = this.rightRemainder.isEmpty() ? ItemStack.EMPTY : this.rightRemainder.copy();
		
		this.inputSlots.setItem(0, finalLeft);
		this.inputSlots.setItem(1, finalRight);
		
		this.leftRemainder = ItemStack.EMPTY;
		this.rightRemainder = ItemStack.EMPTY;
		
		this.access.execute((level, pos) -> level.levelEvent(1030, pos, 0));
	}
	
	@Override
	public void removed(@NotNull Player player) {
		super.removed(player);
		this.access.execute((level, pos) -> this.clearContainer(player, this.inputSlots));
	}
	
	@Override
	public boolean stillValid(@NotNull Player player) {
		return stillValid(this.access, player, ModBlocks.ADVANCED_ANVIL.get());
	}
	
	@Override
	public @NotNull ItemStack quickMoveStack(@NotNull Player player, int index) {
		ItemStack itemStack;
		Slot slot = this.slots.get(index);
		
		if (!slot.hasItem())
			return ItemStack.EMPTY;
		
		ItemStack itemStack1 = slot.getItem();
		itemStack = itemStack1.copy();
		
		if (index == 2) { // Output Slot
			if (!this.moveItemStackTo(itemStack1, 3, 39, true))
				return ItemStack.EMPTY;
			
			slot.onQuickCraft(itemStack1, itemStack);
		} else if (index == 0 || index == 1) { // Input Slots
			if (!this.moveItemStackTo(itemStack1, 3, 39, false))
				return ItemStack.EMPTY;
		} else if (index >= 3 && index < 39) { // Player Inventory
			if (!this.moveItemStackTo(itemStack1, 0, 2, false))
				return ItemStack.EMPTY;
		}
		
		if (itemStack1.isEmpty()) {
			slot.setByPlayer(ItemStack.EMPTY);
		} else {
			slot.setChanged();
		}
		
		if (itemStack1.getCount() == itemStack.getCount()) {
			return ItemStack.EMPTY;
		}
		
		slot.onTake(player, itemStack1);
		
		return itemStack;
	}
	
	public void setItemName(String name) {
		this.itemName = name;
		if (this.getSlot(2).hasItem()) {
			ItemStack resultStack = this.getSlot(2).getItem();
			if (name.isEmpty() || name.equals(this.getSlot(0).getItem().getHoverName().getString())) {
				resultStack.remove(DataComponents.CUSTOM_NAME);
			} else {
				resultStack.set(DataComponents.CUSTOM_NAME, Component.literal(this.itemName));
			}
		}
		this.updateResult();
	}
}