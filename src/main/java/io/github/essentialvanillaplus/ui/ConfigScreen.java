package io.github.essentialvanillaplus.ui;

import io.github.essentialvanillaplus.EssentialVanillaPlus;
import io.github.essentialvanillaplus.config.ModConfig;
import io.github.essentialvanillaplus.feature.FullbrightState;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;

public class ConfigScreen extends Screen {
	@Nullable
	private final Screen parent;

	public ConfigScreen(@Nullable Screen parent) {
		super(Component.translatable("screen.essentialvanillaplus.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		ModConfig cfg = EssentialVanillaPlus.config();
		int leftX = this.width / 2 - 155;
		int rightX = this.width / 2 + 5;
		int colW = 150;
		int rowH = 24;
		int y = 40;

		addRenderableWidget(CycleButton.onOffBuilder(cfg.fullbrightEnabled)
			.create(leftX, y, colW, 20, Component.translatable("option.essentialvanillaplus.fullbright"),
				(btn, val) -> {
					cfg.fullbrightEnabled = val;
					FullbrightState.setEnabled(val);
				}));

		addRenderableWidget(CycleButton.onOffBuilder(cfg.zoomEnabled)
			.create(rightX, y, colW, 20, Component.translatable("option.essentialvanillaplus.zoom"),
				(btn, val) -> cfg.zoomEnabled = val));
		y += rowH;

		addRenderableWidget(CycleButton.onOffBuilder(cfg.smoothZoom)
			.create(leftX, y, colW, 20, Component.translatable("option.essentialvanillaplus.zoom_smooth"),
				(btn, val) -> cfg.smoothZoom = val));

		addRenderableWidget(new ZoomSlider(rightX, y, colW, 20, cfg));
		y += rowH;

		addRenderableWidget(CycleButton.onOffBuilder(cfg.shulkerPreviewEnabled)
			.create(leftX, y, colW, 20, Component.translatable("option.essentialvanillaplus.shulker_preview"),
				(btn, val) -> cfg.shulkerPreviewEnabled = val));

		addRenderableWidget(CycleButton.onOffBuilder(cfg.showEmptyShulkerTooltip)
			.create(rightX, y, colW, 20, Component.translatable("option.essentialvanillaplus.shulker_empty"),
				(btn, val) -> cfg.showEmptyShulkerTooltip = val));
		y += rowH;

		addRenderableWidget(CycleButton.onOffBuilder(cfg.saturationOverlayEnabled)
			.create(leftX, y, colW, 20, Component.translatable("option.essentialvanillaplus.saturation"),
				(btn, val) -> cfg.saturationOverlayEnabled = val));

		addRenderableWidget(CycleButton.onOffBuilder(cfg.heldFoodPreviewEnabled)
			.create(rightX, y, colW, 20, Component.translatable("option.essentialvanillaplus.food_preview"),
				(btn, val) -> cfg.heldFoodPreviewEnabled = val));
		y += rowH;

		addRenderableWidget(CycleButton.onOffBuilder(cfg.exhaustionBarEnabled)
			.create(leftX, y, colW, 20, Component.translatable("option.essentialvanillaplus.exhaustion"),
				(btn, val) -> cfg.exhaustionBarEnabled = val));

		addRenderableWidget(CycleButton.onOffBuilder(cfg.freecamDisableOnDamage)
			.create(rightX, y, colW, 20, Component.translatable("option.essentialvanillaplus.freecam_damage"),
				(btn, val) -> cfg.freecamDisableOnDamage = val));
		y += rowH;

		addRenderableWidget(new FreeCamSpeedSlider(this.width / 2 - 100, y, 200, 20, cfg));

		addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, btn -> onClose())
			.bounds(this.width / 2 - 100, this.height - 32, 200, 20)
			.build());
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor gui) {
		super.extractRenderState(gui);
		gui.centeredText(this.font, this.title, this.width / 2, 16, 0xFFFFFFFF);
	}

	@Override
	public void onClose() {
		EssentialVanillaPlus.config().save();
		if (this.minecraft != null) {
			this.minecraft.gui.setScreen(this.parent);
		}
	}

	private static final class ZoomSlider extends AbstractSliderButton {
		private final ModConfig cfg;

		ZoomSlider(int x, int y, int w, int h, ModConfig cfg) {
			super(x, y, w, h, Component.empty(), (cfg.defaultZoomDivisor - 1.5) / 10.5);
			this.cfg = cfg;
			updateMessage();
		}

		@Override
		protected void updateMessage() {
			String formatted = String.format(Locale.ROOT, "%.1f", cfg.defaultZoomDivisor);
			setMessage(Component.translatable("option.essentialvanillaplus.zoom_divisor", formatted));
		}

		@Override
		protected void applyValue() {
			cfg.defaultZoomDivisor = (float) (1.5 + this.value * 10.5);
		}
	}

	private static final class FreeCamSpeedSlider extends AbstractSliderButton {
		private final ModConfig cfg;

		FreeCamSpeedSlider(int x, int y, int w, int h, ModConfig cfg) {
			super(x, y, w, h, Component.empty(), (cfg.freecamSpeed - 0.15) / 2.85);
			this.cfg = cfg;
			updateMessage();
		}

		@Override
		protected void updateMessage() {
			String formatted = String.format(Locale.ROOT, "%.2f", cfg.freecamSpeed);
			setMessage(Component.translatable("option.essentialvanillaplus.freecam_speed", formatted));
		}

		@Override
		protected void applyValue() {
			cfg.freecamSpeed = (float) (0.15 + this.value * 2.85);
		}
	}
}
