package io.github.essentialvanillaplus.mixin;

import io.github.essentialvanillaplus.feature.HungerOverlay;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class HudMixin {
	@Inject(method = "extractFood", at = @At("TAIL"))
	private void evp$extractSaturationOverlay(GuiGraphicsExtractor gui, Player player, int y, int right, CallbackInfo ci) {
		HungerOverlay.render(gui, player, y, right);
	}
}
