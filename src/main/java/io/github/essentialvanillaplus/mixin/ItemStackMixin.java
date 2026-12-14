package io.github.essentialvanillaplus.mixin;

import io.github.essentialvanillaplus.EssentialVanillaPlus;
import io.github.essentialvanillaplus.config.ModConfig;
import io.github.essentialvanillaplus.feature.ShulkerTooltipData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
	@Shadow
	public abstract Item getItem();

	@Inject(method = "getTooltipImage", at = @At("HEAD"), cancellable = true)
	private void evp$attachShulkerTooltip(CallbackInfoReturnable<Optional<TooltipComponent>> cir) {
		ModConfig cfg = EssentialVanillaPlus.config();
		if (!cfg.shulkerPreviewEnabled) {
			return;
		}
		if (!(this.getItem() instanceof BlockItem blockItem)) {
			return;
		}
		if (!(blockItem.getBlock() instanceof ShulkerBoxBlock shulker)) {
			return;
		}

		ItemStack self = (ItemStack) (Object) this;
		ItemContainerContents contents = self.get(DataComponents.CONTAINER);
		ShulkerTooltipData data = ShulkerTooltipData.from(contents, shulker.getColor());
		if (data.empty() && !cfg.showEmptyShulkerTooltip) {
			return;
		}
		cir.setReturnValue(Optional.of(data));
	}
}
