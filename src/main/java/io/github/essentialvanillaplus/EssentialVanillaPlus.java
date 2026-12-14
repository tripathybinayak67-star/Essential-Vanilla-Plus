package io.github.essentialvanillaplus;

import io.github.essentialvanillaplus.config.ModConfig;
import io.github.essentialvanillaplus.feature.FreeCamState;
import io.github.essentialvanillaplus.feature.FullbrightState;
import io.github.essentialvanillaplus.feature.ZoomState;
import io.github.essentialvanillaplus.ui.ConfigScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EssentialVanillaPlus implements ClientModInitializer {
	public static final String MOD_ID = "essentialvanillaplus";
	public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);

	private static ModConfig config = new ModConfig();

	@Override
	public void onInitializeClient() {
		config = ModConfig.load();
		FullbrightState.setEnabled(config.fullbrightEnabled);
	}

	public static ModConfig config() {
		return config;
	}

	public static void onClientTick(Minecraft mc) {
		if (mc.player == null || mc.level == null) {
			ZoomState.reset();
			FreeCamState.disable(mc, false);
			return;
		}

		while (Keybinds.FULLBRIGHT.consumeClick()) {
			FullbrightState.toggle(mc);
		}

		while (Keybinds.FREECAM.consumeClick()) {
			FreeCamState.toggle(mc);
		}

		while (Keybinds.CONFIG.consumeClick()) {
			if (mc.gui.screen() == null) {
				mc.gui.setScreen(new ConfigScreen(null));
			}
		}

		boolean zoomHeld = config.zoomEnabled && mc.gui.screen() == null && Keybinds.ZOOM.isDown();
		ZoomState.tick(zoomHeld);
		FreeCamState.tick(mc);
	}
}
