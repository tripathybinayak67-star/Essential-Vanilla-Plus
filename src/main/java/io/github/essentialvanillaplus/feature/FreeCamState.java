package io.github.essentialvanillaplus.feature;

import io.github.essentialvanillaplus.EssentialVanillaPlus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class FreeCamState {
	private static boolean active;

	private static double x, y, z;
	private static double prevX, prevY, prevZ;
	private static double velX, velY, velZ;
	private static float yaw, pitch;
	private static float prevYaw, prevPitch;
	private static float speedMultiplier = 1.0f;

	private FreeCamState() {
	}

	public static boolean isActive() {
		return active;
	}

	public static void toggle(Minecraft mc) {
		if (active) {
			disable(mc, true);
		} else {
			enable(mc);
		}
	}

	public static void enable(Minecraft mc) {
		LocalPlayer player = mc.player;
		if (player == null) {
			return;
		}
		Vec3 eye = player.getEyePosition();
		x = prevX = eye.x;
		y = prevY = eye.y;
		z = prevZ = eye.z;
		velX = velY = velZ = 0.0;
		yaw = prevYaw = player.getYRot();
		pitch = prevPitch = player.getXRot();
		speedMultiplier = 1.0f;
		active = true;

		player.sendOverlayMessage(Component.translatable("message.essentialvanillaplus.freecam.on"));
	}

	public static void disable(Minecraft mc, boolean notify) {
		if (!active) {
			return;
		}
		active = false;
		velX = velY = velZ = 0.0;

		if (notify && mc.player != null) {
			mc.player.sendOverlayMessage(Component.translatable("message.essentialvanillaplus.freecam.off"));
		}
	}

	public static void onPlayerDamaged(Minecraft mc) {
		if (!active || !EssentialVanillaPlus.config().freecamDisableOnDamage) {
			return;
		}
		active = false;
		velX = velY = velZ = 0.0;
		if (mc.player != null) {
			mc.player.sendOverlayMessage(Component.translatable("message.essentialvanillaplus.freecam.damage"));
		}
	}

	public static void turn(double dx, double dy) {
		if (!active) {
			return;
		}
		yaw += (float) (dx * 0.15);
		pitch = Math.clamp(pitch + (float) (dy * 0.15), -90.0f, 90.0f);
	}

	public static void adjustSpeed(double scrollDelta) {
		if (!active || scrollDelta == 0.0) {
			return;
		}
		float factor = scrollDelta > 0 ? 1.15f : (1.0f / 1.15f);
		speedMultiplier = Math.clamp(speedMultiplier * factor, 0.2f, 5.0f);
	}

	public static void tick(Minecraft mc) {
		if (!active) {
			return;
		}
		prevX = x;
		prevY = y;
		prevZ = z;
		prevYaw = yaw;
		prevPitch = pitch;

		if (mc.gui.screen() != null) {
			velX *= 0.6;
			velY *= 0.6;
			velZ *= 0.6;
			x += velX;
			y += velY;
			z += velZ;
			return;
		}

		Options opts = mc.options;
		double forward = (opts.keyUp.isDown() ? 1.0 : 0.0) - (opts.keyDown.isDown() ? 1.0 : 0.0);
		double strafe = (opts.keyLeft.isDown() ? 1.0 : 0.0) - (opts.keyRight.isDown() ? 1.0 : 0.0);
		double vertical = (opts.keyJump.isDown() ? 1.0 : 0.0) - (opts.keyShift.isDown() ? 1.0 : 0.0);

		double baseSpeed = EssentialVanillaPlus.config().freecamSpeed * speedMultiplier;
		if (opts.keySprint.isDown()) {
			baseSpeed *= 2.0;
		}

		double rad = Math.toRadians(yaw);
		double sin = Math.sin(rad);
		double cos = Math.cos(rad);

		double wishX = strafe * cos - forward * sin;
		double wishZ = forward * cos + strafe * sin;
		double horizLen = Math.hypot(wishX, wishZ);
		if (horizLen > 1.0) {
			wishX /= horizLen;
			wishZ /= horizLen;
		}

		double targetVX = wishX * baseSpeed;
		double targetVY = vertical * baseSpeed;
		double targetVZ = wishZ * baseSpeed;

		velX = Mth.lerp(0.45, velX, targetVX);
		velY = Mth.lerp(0.45, velY, targetVY);
		velZ = Mth.lerp(0.45, velZ, targetVZ);

		x += velX;
		y += velY;
		z += velZ;
	}

	public static double lerpX(float pt) {
		return Mth.lerp(pt, prevX, x);
	}

	public static double lerpY(float pt) {
		return Mth.lerp(pt, prevY, y);
	}

	public static double lerpZ(float pt) {
		return Mth.lerp(pt, prevZ, z);
	}

	public static float lerpYaw(float pt) {
		return Mth.rotLerp(pt, prevYaw, yaw);
	}

	public static float lerpPitch(float pt) {
		return Mth.lerp(pt, prevPitch, pitch);
	}
}
