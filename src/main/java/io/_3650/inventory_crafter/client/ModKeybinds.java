package io._3650.inventory_crafter.client;

import com.mojang.blaze3d.platform.InputConstants;

import io._3650.inventory_crafter.InventoryCrafter;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

public class ModKeybinds {

	public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(ResourceLocation.fromNamespaceAndPath(InventoryCrafter.MOD_ID, "main"));

	public static final KeyMapping INVENTORY_CRAFTING = createKeybind("inventory_crafting", InputConstants.KEY_V, CATEGORY);

	public static void init(RegisterKeyMappingsEvent event) {
		event.registerCategory(CATEGORY);
		event.register(INVENTORY_CRAFTING);
	}

	private static KeyMapping createKeybind(String name, int keycode, KeyMapping.Category category) {
		return new KeyMapping("key." + InventoryCrafter.MOD_ID + "." + name, InputConstants.Type.KEYSYM, keycode, category);
	}

	public static boolean isKeyPressed(KeyMapping key) {
		return key != null && key.isDown();
	}

}