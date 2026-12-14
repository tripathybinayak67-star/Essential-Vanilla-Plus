package io.github.essentialvanillaplus.mixin;

import io.github.essentialvanillaplus.feature.FreeCamState;
import io.github.essentialvanillaplus.feature.ZoomState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {
	@Shadow
	@Final
	private Minecraft minecraft;

	@Redirect(
		method = "turnPlayer",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V")
	)
	private void evp$redirectTurn(LocalPlayer player, double dx, double dy) {
		double scale = ZoomState.sensitivityScale();
		double sx = dx * scale;
		double sy = dy * scale;

		if (FreeCamState.isActive()) {
			FreeCamState.turn(sx, sy);
		} else {
			player.turn(sx, sy);
		}
	}

	@Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
	private void evp$onScroll(long window, double xOffset, double yOffset, CallbackInfo ci) {
		if (minecraft.gui.screen() != null || yOffset == 0.0) {
			return;
		}
		if (ZoomState.isActive()) {
			ZoomState.adjustZoom(yOffset);
			ci.cancel();
		} else if (FreeCamState.isActive()) {
			FreeCamState.adjustSpeed(yOffset);
			ci.cancel();
		}
	}
}
