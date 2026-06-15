package com.kissene3.advancedanvil.client;

import com.kissene3.advancedanvil.menu.AdvancedAnvilMenu;
import com.kissene3.advancedanvil.util.AnvilRenamePayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

public class AdvancedAnvilScreen extends AbstractContainerScreen<AdvancedAnvilMenu> {
	private static final ResourceLocation ANVIL_LOCATION = ResourceLocation.withDefaultNamespace("textures/gui/container/anvil.png");
	private EditBox nameField;
	
	public AdvancedAnvilScreen(@NotNull AdvancedAnvilMenu menu, @NotNull Inventory playerInventory, @NotNull Component title) {
		super(menu, playerInventory, title);
		this.imageWidth = 176;
		this.imageHeight = 166;
		this.titleLabelX = 60;
		this.titleLabelY = 6;
		this.inventoryLabelX = 8;
		this.inventoryLabelY = 72;
	}
	
	@Override
	protected void init() {
		super.init();
		int x = (this.width - this.imageWidth) / 2;
		int y = (this.height - this.imageHeight) / 2;
		
		this.nameField = new EditBox(this.font, x + 62, y + 24, 103, 12, Component.translatable("container.repair.search_item"));
		this.nameField.setCanLoseFocus(false);
		this.nameField.setTextColor(0xFFFFFFFF);
		this.nameField.setTextColorUneditable(0xFFFFFFFF);
		this.nameField.setBordered(false);
		this.nameField.setMaxLength(50);
		this.nameField.setResponder(this::onNameChanged);
		this.nameField.setValue("");
		
		this.nameField.setEditable(false);
		this.nameField.active = false;
		
		this.addWidget(this.nameField);
		this.setInitialFocus(this.nameField);
	}
	
	@Override
	public void resize(@NotNull Minecraft minecraft, int width, int height) {
		String s = this.nameField.getValue();
		this.init(minecraft, width, height);
		this.nameField.setValue(s);
	}
	
	private void onNameChanged(@NotNull String newName) {
		if (!this.menu.getSlot(0).hasItem()) return;
		
		this.menu.setItemName(newName);
		PacketDistributor.sendToServer(new AnvilRenamePayload(newName));
	}
	
	@Override
	public void containerTick() {
		super.containerTick();
		Slot leftSlot = this.menu.getSlot(0);
		if (this.nameField != null) {
			boolean hasItem = leftSlot.hasItem();
			if (hasItem != this.nameField.active) {
				this.nameField.setEditable(hasItem);
				this.nameField.active = hasItem;
				if (hasItem) {
					this.nameField.setValue(leftSlot.getItem().getHoverName().getString());
				} else {
					this.nameField.setValue("");
				}
			}
		}
	}
	
	@Override
	public boolean keyPressed(int keyCode, int scanCode, int innovators) {
		if (keyCode == 256) {
			this.onClose();
			return true;
		}
		if (this.nameField.keyPressed(keyCode, scanCode, innovators) || this.nameField.canConsumeInput()) {
			return true;
		}
		return super.keyPressed(keyCode, scanCode, innovators);
	}
	
	@Override
	public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
		super.render(guiGraphics, mouseX, mouseY, partialTick);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}
	
	@Override
	protected void renderBg(@NotNull GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
		int x = (this.width - this.imageWidth) / 2;
		int y = (this.height - this.imageHeight) / 2;
		
		guiGraphics.blit(ANVIL_LOCATION, x, y, 0, 0, this.imageWidth, this.imageHeight);
		
		if (this.nameField != null) {
			int textX = x + 59;
			int textY = y + 20;
			int textWidth = 110;
			int textHeight = 16;
			
			if (this.nameField.active) {
				guiGraphics.blitSprite(ResourceLocation.withDefaultNamespace("container/anvil/text_field"), textX, textY, textWidth, textHeight);
				
				this.nameField.setTextColor(0xFFFFFFFF);
				this.nameField.render(guiGraphics, mouseX, mouseY, partialTick);
			} else {
				guiGraphics.blitSprite(ResourceLocation.withDefaultNamespace("container/anvil/text_field_disabled"), textX, textY, textWidth, textHeight);
				
				this.nameField.setTextColor(0x00000000);
			}
		}
	}
	
	@Override
	protected void renderLabels(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY) {
		super.renderLabels(guiGraphics, mouseX, mouseY);
		
		int costValue = this.getMenu().getCost();
		if (costValue > 0) {
			int color = 0x80FF20; // Vanilla Green
			Component text = Component.translatable("container.repair.cost", costValue);
			
			var localPlayer = Minecraft.getInstance().player;
			if (localPlayer != null) {
				if (!localPlayer.getAbilities().instabuild && localPlayer.experienceLevel < costValue) {
					color = 0xFF6060; // Error Red
				}
			}
			
			int textWidth = this.font.width(text);
			int x = this.imageWidth - 8 - textWidth;
			int y = 70;
			
			guiGraphics.fill(x - 2, y - 2, this.imageWidth - 8 + 2, y + 10, 0x4F000000);
			guiGraphics.drawString(this.font, text, x, y, color, true);
		}
	}
}