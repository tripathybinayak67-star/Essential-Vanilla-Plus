package io.github.essentialvanillaplus.mixin;

import io.github.essentialvanillaplus.feature.FreeCamState;
import io.github.essentialvanillaplus.feature.ZoomState;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class CameraMixin {
	@Shadow
	private boolean detached;

	@Shadow
	protected abstract void setRotation(float yRot, float xRot);

	@Shadow
	protected abstract void setPosition(double x, double y, double z);

	@Inject(method = "calculateFov", at = @At("RETURN"), cancellable = true)
	private void evp$applyZoomFov(float partialTick, CallbackInfoReturnable<Float> cir) {
		float factor = ZoomState.currentFactor(partialTick);
		if (factor > 1.0001f) {
			cir.setReturnValue(cir.getReturnValueF() / factor);
		}
	}

	@Inject(method = "alignWithEntity", at = @At("HEAD"), cancellable = true)
	private void evp$applyFreeCamPose(float partialTick, CallbackInfo ci) {
		if (!FreeCamState.isActive()) {
			return;
		}
		this.detached = true;
		this.setRotation(FreeCamState.lerpYaw(partialTick), FreeCamState.lerpPitch(partialTick));
		this.setPosition(
			FreeCamState.lerpX(partialTick),
			FreeCamState.lerpY(partialTick),
			FreeCamState.lerpZ(partialTick)
		);
		ci.cancel();
	}
}
