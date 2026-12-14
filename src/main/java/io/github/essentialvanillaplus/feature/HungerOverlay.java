package io.github.essentialvanillaplus.feature;

import io.github.essentialvanillaplus.EssentialVanillaPlus;
import io.github.essentialvanillaplus.config.ModConfig;
import io.github.essentialvanillaplus.mixin.FoodDataAccessor;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;

public final class HungerOverlay {
	private static final Identifier FOOD_HALF = Identifier.withDefaultNamespace("hud/food_half");
	private static final Identifier FOOD_FULL = Identifier.withDefaultNamespace("hud/food_full");

	private static final int GOLD = 0xFFFFD046;
	private static final int GOLD_DARK = 0xCC9E6B00;
	private static final int EXHAUST_BG = 0x66000000;
	private static final int EXHAUST_FILL = 0xBBD8D8D8;

	private HungerOverlay() {
	}

	public static void render(GuiGraphicsExtractor gui, Player player, int top, int right) {
		ModConfig cfg = EssentialVanillaPlus.config();
		FoodData food = player.getFoodData();

		if (cfg.exhaustionBarEnabled && food instanceof FoodDataAccessor accessor) {
			float exhaustion = Math.clamp(accessor.evp$getExhaustionLevel() / 4.0f, 0.0f, 1.0f);
			if (exhaustion > 0.01f) {
				int barWidth = 81;
				int barLeft = right - barWidth;
				int barY = top + 9;
				int filled = Math.round(barWidth * exhaustion);
				gui.fill(barLeft, barY, right, barY + 1, EXHAUST_BG);
				gui.fill(right - filled, barY, right, barY + 1, EXHAUST_FILL);
			}
		}

		float saturation = food.getSaturationLevel();
		if (cfg.saturationOverlayEnabled && saturation > 0.0f) {
			drawSaturationPips(gui, top, right, saturation, 1.0f);
		}

		if (!cfg.heldFoodPreviewEnabled) {
			return;
		}

		FoodProperties held = findHeldFood(player);
		if (held == null) {
			return;
		}

		int currentFood = food.getFoodLevel();
		if (currentFood >= 20 && !held.canAlwaysEat()) {
			return;
		}

		float pulse = 0.45f + 0.35f * Mth.sin((System.currentTimeMillis() % 1200L) / 1200.0f * Mth.TWO_PI);
		int restoredFood = Math.min(20, currentFood + held.nutrition());
		float restoredSat = Math.min(restoredFood, saturation + held.saturation());

		if (restoredFood > currentFood) {
			drawFoodPreview(gui, top, right, currentFood, restoredFood, pulse);
		}
		if (cfg.saturationOverlayEnabled && restoredSat > saturation) {
			drawSaturationPips(gui, top, right, restoredSat, pulse);
		}
	}

	private static FoodProperties findHeldFood(Player player) {
		ItemStack main = player.getMainHandItem();
		FoodProperties props = main.get(DataComponents.FOOD);
		if (props != null) {
			return props;
		}
		ItemStack off = player.getOffhandItem();
		return off.get(DataComponents.FOOD);
	}

	private static void drawFoodPreview(GuiGraphicsExtractor gui, int top, int right, int fromFood, int toFood, float alpha) {
		int color = ARGB.color(Math.round(alpha * 255.0f), 255, 255, 255);
		int startIcon = fromFood / 2;
		int endIcon = (toFood + 1) / 2;

		for (int i = startIcon; i < endIcon && i < 10; i++) {
			int x = right - i * 8 - 9;
			int threshold = i * 2 + 1;
			Identifier sprite = (threshold < toFood) ? FOOD_FULL : FOOD_HALF;
			gui.blitSprite(GuiPipeline.TEXTURED, sprite, x, top, 9, 9, color);
		}
	}

	private static void drawSaturationPips(GuiGraphicsExtractor gui, int top, int right, float saturation, float alpha) {
		int units = Mth.ceil(saturation);
		int icons = Math.min(10, (units + 1) / 2);
		int mainColor = applyAlpha(GOLD, alpha);
		int edgeColor = applyAlpha(GOLD_DARK, alpha);

		for (int i = 0; i < icons; i++) {
			int x = right - i * 8 - 9;
			boolean full = (i * 2 + 2) <= units;

			if (full) {
				gui.fill(x + 1, top, x + 8, top + 1, mainColor);
				gui.fill(x + 1, top + 8, x + 8, top + 9, mainColor);
				gui.fill(x, top + 1, x + 1, top + 8, mainColor);
				gui.fill(x + 8, top + 1, x + 9, top + 8, mainColor);
				gui.fill(x + 1, top + 1, x + 2, top + 2, edgeColor);
				gui.fill(x + 7, top + 7, x + 8, top + 8, edgeColor);
			} else {
				// Half saturation highlights the right half of the drumstick icon
				gui.fill(x + 4, top, x + 8, top + 1, mainColor);
				gui.fill(x + 4, top + 8, x + 8, top + 9, mainColor);
				gui.fill(x + 8, top + 1, x + 9, top + 8, mainColor);
				gui.fill(x + 4, top + 1, x + 5, top + 8, edgeColor);
			}
		}
	}

	private static int applyAlpha(int argb, float factor) {
		int a = Math.round(((argb >>> 24) & 0xFF) * factor);
		return (a << 24) | (argb & 0x00FFFFFF);
	}
}
