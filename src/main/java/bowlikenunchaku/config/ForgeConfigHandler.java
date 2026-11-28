package bowlikenunchaku.config;

import bowlikenunchaku.Tags;
import com.google.common.collect.Lists;
import meldexun.betterconfig.api.BetterConfig;
import meldexun.betterconfig.api.BetterConfigManager;
import net.minecraft.item.ItemBow;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.ArrayList;

@BetterConfig(modid = Tags.MODID, version = Tags.CFG_VERSION)
public class ForgeConfigHandler {

	@Config.Comment("Client-Side Options")
	@Config.Name("Client Options")
	public static ClientConfig client = new ClientConfig();

	@Config.Name("Mod Compatibility")
	public static CompatibilityConfig compat = new CompatibilityConfig();

	public static class CompatibilityConfig {

		@Config.Name("Crossbow Like Nunchaku (Better Survival)")
		public boolean betterSurvivalCrossbow = true;

		@Config.Name("Crossbow Like Nunchaku (Spartan Weaponry)")
		public boolean spartanWeaponryCrossbow = true;

		@Config.Name("Throwing Weapons Like Nunchaku (Spartan Weaponry)")
		public boolean spartanWeaponryThrowing = true;
	}

	public static class ClientConfig {

		@Config.Comment({
				"Behavior for the Melee Attack Keybind:",
				"    SUCCESS - Hold Attack Key for bow to auto attack",
				"    FAIL - Hold Attack Key to prevent bow auto attack",
				"    PASS - No restriction, bow will always auto attack"
		})
		@Config.Name("Attack Keybind Behavior")
		public EnumActionResult attackKeyBehavior = EnumActionResult.PASS;

		@Config.Comment({
				"Settings used with the increase/decrease Fire Rate keybinds:",
				"    1st - Default change in ticks",
				"    2nd - Change in ticks while holding SHIFT",
				"    3rd - Maximum fire rate able to be set",
				"Using a custom fire rate is intended for saving ammo and matching mob's iframes."
		})
		@Config.Name("Bow Fire Rate Settings")
		public Vec3i fireRateSettings = new Vec3i(10, 1, 20);

		@Config.Comment({
				"The render offset from the center crosshair when showing the current fire rate.",
				"Fire Rate shows when changing it or when auto attacking with it."
		})
		@Config.Name("Hud Fire Rate Render Offset")
		public Vec3i hudRenderOffsets = new Vec3i(8, 8, 0);

		@Config.Comment("Item classes whitelisted for handling")
		@Config.Name("Item Class Whitelist")
		public String[] itemClassWhitelist = new String[]{
				ItemBow.class.getName()
		};

		@Config.Comment("Item classes blacklisted for handling")
		@Config.Name("Item Class Blacklist")
		public String[] itemClassBlacklist = new String[]{
				"com.mujmajnkraft.bettersurvival.items.ItemCrossbow",
				"com.Fishmod.mod_LavaCow.item.ItemPiranhaLauncher"
		};

		@Config.Comment("Item ids in the format \"domain:itemname\" whitelisted for handling")
		@Config.Name("Item ID Whitelist")
		public ArrayList<ResourceLocation> itemIDWhitelist = Lists.newArrayList();

		@Config.Comment("Item ids in the format \"domain:itemname\" blacklisted from handling")
		@Config.Name("Item ID Blacklist")
		public ArrayList<ResourceLocation> itemIDBlacklist = Lists.newArrayList();
	}

	@Mod.EventBusSubscriber
	private static class EventHandler{
		@SubscribeEvent
		public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
			if(event.getModID().equals(Tags.MODID)) {
				BetterConfigManager.sync(Tags.MODID);
			}
		}
	}
}