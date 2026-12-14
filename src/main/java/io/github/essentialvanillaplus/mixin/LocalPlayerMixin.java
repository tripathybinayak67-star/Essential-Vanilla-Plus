package io.github.essentialvanillaplus.mixin;

import io.github.essentialvanillaplus.feature.FreeCamState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
	@Shadow
	@Final
	protected Minecraft minecraft;

	@Inject(method = "hurtTo", at = @At("HEAD"))
	private void evp$exitFreeCamOnHurt(float newHealth, CallbackInfo ci) {
		LocalPlayer self = (LocalPlayer) (Object) this;
		if (newHealth < self.getHealth()) {
			FreeCamState.onPlayerDamaged(this.minecraft);
		}
	}
}
