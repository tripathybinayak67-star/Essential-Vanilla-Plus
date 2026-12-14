package io.github.essentialvanillaplus.feature;

import io.github.essentialvanillaplus.EssentialVanillaPlus;
import net.minecraft.util.Mth;

public final class ZoomState {
	private static final float MIN_DIVISOR = 1.5f;
	private static final float MAX_DIVISOR = 16.0f;

	private static boolean active;
	private static float targetDivisor = 4.0f;
	private static float currentFactor = 1.0f;
	private static float prevFactor = 1.0f;

	private ZoomState() {
	}

	public static boolean isActive() {
		return active;
	}

	public static void tick(boolean held) {
		if (held && !active) {
			targetDivisor = EssentialVanillaPlus.config().defaultZoomDivisor;
		}
		active = held;

		prevFactor = currentFactor;
		float goal = active ? targetDivisor : 1.0f;

		if (EssentialVanillaPlus.config().smoothZoom) {
			currentFactor += (goal - currentFactor) * 0.35f;
			if (Math.abs(goal - currentFactor) < 0.005f) {
				currentFactor = goal;
			}
		} else {
			currentFactor = goal;
			prevFactor = goal;
		}
	}

	public static void adjustZoom(double scrollDelta) {
		if (!active || scrollDelta == 0.0) {
			return;
		}
		float factor = scrollDelta > 0 ? 1.18f : (1.0f / 1.18f);
		targetDivisor = Math.clamp(targetDivisor * factor, MIN_DIVISOR, MAX_DIVISOR);
	}

	public static float currentFactor(float partialTick) {
		if (prevFactor <= 1.0001f && currentFactor <= 1.0001f) {
			return 1.0f;
		}
		return Mth.lerp(partialTick, prevFactor, currentFactor);
	}

	public static double sensitivityScale() {
		if (!active && currentFactor <= 1.01f) {
			return 1.0;
		}
		return 1.0 / Math.max(1.0, currentFactor);
	}

	public static void reset() {
		active = false;
		currentFactor = 1.0f;
		prevFactor = 1.0f;
	}
}
