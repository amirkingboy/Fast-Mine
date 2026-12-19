package com.amir.fastmine;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.BlockState;

public class FastMine implements ModInitializer {
	public static final String MOD_ID = "fastmine";

	/** How many times faster blocks break. Change this number to taste. */
	public static final float MULTIPLIER = 5.0f;

	/** Master on/off switch (toggled with the key, default R). */
	public static volatile boolean enabled = true;

	@Override
	public void onInitialize() {
	}

	public static boolean appliesTo(BlockState state) {
		return enabled;
	}
}
