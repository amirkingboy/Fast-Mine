package com.amir.fastmine;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;

public class FastMine implements ModInitializer {
	public static final String MOD_ID = "fastmine";

	/** How many times faster blocks break. Change this number to taste. */
	public static final float MULTIPLIER = 5.0f;

	/** Master on/off switch (toggled with the key, default R). */
	public static volatile boolean enabled = true;

	/** true = only stone-type blocks, false = every block (toggled with the key, default V). */
	public static volatile boolean stoneOnly = false;

	@Override
	public void onInitialize() {
		// Nothing to do here: the speed boost is applied in PlayerEntityMixin.
	}

	public static boolean appliesTo(BlockState state) {
		if (!enabled) {
			return false;
		}
		if (!stoneOnly) {
			return true;
		}
		return state.isIn(BlockTags.BASE_STONE_OVERWORLD) // stone, granite, diorite, andesite, tuff, deepslate
				|| state.isOf(Blocks.COBBLESTONE)
				|| state.isOf(Blocks.COBBLED_DEEPSLATE)
				|| state.isOf(Blocks.MOSSY_COBBLESTONE)
				|| state.isOf(Blocks.NETHERRACK)
				|| state.isOf(Blocks.BLACKSTONE)
				|| state.isOf(Blocks.BASALT)
				|| state.isOf(Blocks.END_STONE);
	}
}
