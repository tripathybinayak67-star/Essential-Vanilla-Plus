package io.github.essentialvanillaplus.mixin;

import io.github.essentialvanillaplus.EssentialVanillaPlus;
import io.github.essentialvanillaplus.feature.FreeCamState;
import io.github.essentialvanillaplus.feature.ZoomState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftMixin {
	@Inject(method = "tick", at = @At("TAIL"))
	private void evp$onTick(CallbackInfo ci) {
		EssentialVanillaPlus.onClientTick((Minecraft) (Object) this);
	}

	@Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
	private void evp$blockAttackInFreeCam(CallbackInfoReturnable<Boolean> cir) {
		if (FreeCamState.isActive()) {
			cir.setReturnValue(false);
		}
	}

	@Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
	private void evp$blockUseInFreeCam(CallbackInfo ci) {
		if (FreeCamState.isActive()) {
			ci.cancel();
		}
	}

	@Inject(method = "setLevel", at = @At("HEAD"))
	private void evp$resetOnLevelChange(ClientLevel level, CallbackInfo ci) {
		FreeCamState.disable((Minecraft) (Object) this, false);
		ZoomState.reset();
	}

	@Inject(method = "clearClientLevel", at = @At("HEAD"))
	private void evp$resetOnDisconnect(Screen screen, CallbackInfo ci) {
		FreeCamState.disable((Minecraft) (Object) this, false);
		ZoomState.reset();
	}
}
