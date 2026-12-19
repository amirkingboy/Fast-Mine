package com.amir.fastmine;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;

public class FastMineClient implements ClientModInitializer {
	private static KeyBinding toggleKey;
	private static KeyBinding modeKey;

	@Override
	public void onInitializeClient() {
		toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.fastmine.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_R, "category.fastmine"));
		modeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.fastmine.mode", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_V, "category.fastmine"));

		ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
	}

	private void onTick(MinecraftClient client) {
		while (toggleKey.wasPressed()) {
			FastMine.enabled = !FastMine.enabled;
			message(client, Text.literal("FastMine: ")
					.append(FastMine.enabled
							? Text.literal("ON").formatted(Formatting.GREEN)
							: Text.literal("OFF").formatted(Formatting.RED)));
		}
		while (modeKey.wasPressed()) {
			FastMine.stoneOnly = !FastMine.stoneOnly;
			message(client, Text.literal("FastMine mode: ")
					.append(Text.literal(FastMine.stoneOnly ? "Stone only" : "All blocks")
							.formatted(Formatting.YELLOW)));
		}
	}

	private static void message(MinecraftClient client, Text text) {
		if (client.player != null) {
			client.player.sendMessage(text, true); // action bar
		}
	}
}
