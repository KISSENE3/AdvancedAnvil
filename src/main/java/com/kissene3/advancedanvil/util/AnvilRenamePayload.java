package com.kissene3.advancedanvil.util;

import com.kissene3.advancedanvil.init.ModMain;
import com.kissene3.advancedanvil.menu.AdvancedAnvilMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;

public record AnvilRenamePayload(@NotNull String name) implements CustomPacketPayload {
	public static final Type<AnvilRenamePayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(ModMain.MOD_ID, "rename_item"));
	
	public static final StreamCodec<FriendlyByteBuf, AnvilRenamePayload> CODEC = StreamCodec.composite(
			ByteBufCodecs.STRING_UTF8, AnvilRenamePayload::name,
			AnvilRenamePayload::new
	);
	
	@Override
	public @NotNull Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
	
	public static void handle(final @NotNull AnvilRenamePayload payload, final @NotNull IPayloadContext context) {
		context.enqueueWork(() -> {
			if (context.player().containerMenu instanceof AdvancedAnvilMenu anvilMenu) {
				anvilMenu.setItemName(payload.name());
			}
		});
	}
}