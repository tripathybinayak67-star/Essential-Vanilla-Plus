package io.github.essentialvanillaplus;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import java.util.Arrays;

public final class Keybinds {
	public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
		Identifier.fromNamespaceAndPath(EssentialVanillaPlus.MOD_ID, "main")
	);

	public static final KeyMapping FULLBRIGHT = new KeyMapping(
		"key.essentialvanillaplus.fullbright",
		InputConstants.KEY_G,
		CATEGORY
	);

	public static final KeyMapping ZOOM = new KeyMapping(
		"key.essentialvanillaplus.zoom",
		InputConstants.KEY_C,
		CATEGORY
	);

	public static final KeyMapping FREECAM = new KeyMapping(
		"key.essentialvanillaplus.freecam",
		InputConstants.KEY_F6,
		CATEGORY
	);

	public static final KeyMapping CONFIG = new KeyMapping(
		"key.essentialvanillaplus.config",
		InputConstants.KEY_F7,
		CATEGORY
	);

	private static final KeyMapping[] ALL = { FULLBRIGHT, ZOOM, FREECAM, CONFIG };

	private Keybinds() {
	}

	public static KeyMapping[] appendTo(KeyMapping[] existing) {
		for (KeyMapping existingKey : existing) {
			if (existingKey == FULLBRIGHT) {
				return existing;
			}
		}
		KeyMapping[] merged = Arrays.copyOf(existing, existing.length + ALL.length);
		System.arraycopy(ALL, 0, merged, existing.length, ALL.length);
		return merged;
	}
}
