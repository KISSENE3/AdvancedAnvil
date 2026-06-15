package com.kissene3.advancedanvil.init;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.jetbrains.annotations.NotNull;

public class ModConfig {
	public final ModConfigSpec serverSpec;
	private final ServerConfig server;
	
	public ModConfig(){
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
		this.server = new ServerConfig(builder);
		this.serverSpec = builder.build();
	}
	
	public @NotNull ModConfigSpec getServerSpec() {
		return this.serverSpec;
	}
	
	public @NotNull ServerConfig getServer() {
		return this.server;
	}
	
	public static class ServerConfig {
		public final ModConfigSpec.IntValue maxEnchantLevel;
		public final ModConfigSpec.BooleanValue ignoreIncompatibilities;
		public final ModConfigSpec.BooleanValue allowEnchantAnyItem;
		
		public ServerConfig(ModConfigSpec.@NotNull Builder builder) {
			builder.comment("Advanced Anvil Settings")
					.push("advanced_anvil_settings");
			
			this.maxEnchantLevel = builder
					.comment("The maximum enchantment level obtainable by combining two identical enchantments.")
					.defineInRange("max_enchant_level", 255, 1, 255);
			
			this.ignoreIncompatibilities = builder
					.comment("If true, removes conflicts between enchantments (e.g. you can put Sharpness and Smite together)")
					.define("ignore_incompatibilities", true);
			
			this.allowEnchantAnyItem = builder
					.comment("If true, you can apply ANY enchantment to ANY item (e.g. dirt)")
					.define("allow_enchant_any_item", true);
			
			builder.pop();
		}
	}
}
