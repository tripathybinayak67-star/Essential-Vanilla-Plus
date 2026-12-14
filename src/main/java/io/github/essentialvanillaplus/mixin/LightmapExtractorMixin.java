package io.github.essentialvanillaplus.mixin;

import io.github.essentialvanillaplus.feature.FullbrightState;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapRenderStateExtractor.class)
public class LightmapExtractorMixin {
	@Inject(method = "extract", at = @At("TAIL"))
	private void evp$applyFullbright(LightmapRenderState state, float partialTick, CallbackInfo ci) {
		if (!FullbrightState.isEnabled()) {
			return;
		}
		state.brightness = 15.0f;
		state.darknessEffectScale = 0.0f;
		state.bossOverlayWorldDarkening = 0.0f;
	}
}
