package io.github.essentialvanillaplus.feature;

import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import org.jetbrains.annotations.Nullable;

public record ShulkerTooltipData(NonNullList<ItemStack> items, @Nullable DyeColor color, boolean empty)
	implements TooltipComponent {

	public static ShulkerTooltipData from(@Nullable ItemContainerContents contents, @Nullable DyeColor color) {
		NonNullList<ItemStack> slots = NonNullList.withSize(27, ItemStack.EMPTY);
		boolean hasAny = false;
		if (contents != null) {
			contents.copyInto(slots);
			for (ItemStack stack : slots) {
				if (!stack.isEmpty()) {
					hasAny = true;
					break;
				}
			}
		}
		return new ShulkerTooltipData(slots, color, !hasAny);
	}
}
