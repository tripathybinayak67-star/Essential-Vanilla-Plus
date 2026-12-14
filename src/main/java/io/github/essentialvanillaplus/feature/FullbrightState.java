package io.github.essentialvanillaplus.feature;

import io.github.essentialvanillaplus.EssentialVanillaPlus;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class FullbrightState {
	private static boolean enabled;

	private FullbrightState() {
	}

	public static boolean isEnabled() {
		return enabled;
	}

	public static void setEnabled(boolean value) {
		enabled = value;
	}

	public static void toggle(Minecraft mc) {
		enabled = !enabled;
		EssentialVanillaPlus.config().fullbrightEnabled = enabled;
		EssentialVanillaPlus.config().save();

		if (mc.player != null) {
			String key = enabled
				? "message.essentialvanillaplus.fullbright.on"
				: "message.essentialvanillaplus.fullbright.off";
			mc.player.sendOverlayMessage(Component.translatable(key));
		}
	}
}
