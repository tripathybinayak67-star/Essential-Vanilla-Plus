package io.github.essentialvanillaplus.feature;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;

public class ClientShulkerTooltip implements ClientTooltipComponent {
	private static final int COLS = 9;
	private static final int ROWS = 3;
	private static final int SLOT_SIZE = 18;
	private static final int PAD = 4;

	private final ShulkerTooltipData data;

	public ClientShulkerTooltip(ShulkerTooltipData data) {
		this.data = data;
	}

	@Override
	public int getWidth(Font font) {
		if (data.empty()) {
			return font.width(Component.translatable("tooltip.essentialvanillaplus.shulker.empty")) + 4;
		}
		return COLS * SLOT_SIZE + PAD * 2;
	}

	@Override
	public int getHeight(Font font) {
		if (data.empty()) {
			return font.lineHeight + 4;
		}
		return ROWS * SLOT_SIZE + PAD * 2 + 2;
	}

	@Override
	public void extractText(GuiGraphicsExtractor gui, Font font, int x, int y) {
		if (data.empty()) {
			gui.text(font, Component.translatable("tooltip.essentialvanillaplus.shulker.empty"), x + 2, y + 2, 0xFFAAAAAA, true);
		}
	}

	@Override
	public void extractImage(Font font, int x, int y, int width, int height, GuiGraphicsExtractor gui) {
		if (data.empty()) {
			return;
		}

		int panelW = COLS * SLOT_SIZE + PAD * 2;
		int panelH = ROWS * SLOT_SIZE + PAD * 2;
		int border = borderColor(data.color());

		gui.fill(x, y, x + panelW, y + panelH, 0xE0181820);
		gui.fill(x, y, x + panelW, y + 1, border);
		gui.fill(x, y + panelH - 1, x + panelW, y + panelH, border);
		gui.fill(x, y, x + 1, y + panelH, border);
		gui.fill(x + panelW - 1, y, x + panelW, y + panelH, border);

		for (int row = 0; row < ROWS; row++) {
			for (int col = 0; col < COLS; col++) {
				int idx = row * COLS + col;
				int sx = x + PAD + col * SLOT_SIZE;
				int sy = y + PAD + row * SLOT_SIZE;

				gui.fill(sx, sy, sx + SLOT_SIZE - 1, sy + SLOT_SIZE - 1, 0xAA2A2A34);
				gui.fill(sx, sy, sx + SLOT_SIZE - 1, sy + 1, 0x88101016);
				gui.fill(sx, sy, sx + 1, sy + SLOT_SIZE - 1, 0x88101016);

				ItemStack stack = data.items().get(idx);
				if (!stack.isEmpty()) {
					gui.item(stack, sx + 1, sy + 1);
					gui.itemDecorations(font, stack, sx + 1, sy + 1);
				}
			}
		}
	}

	private static int borderColor(DyeColor dye) {
		if (dye == null) {
			return 0xFF976997;
		}
		return switch (dye) {
			case WHITE -> 0xFFF9FFFE;
			case ORANGE -> 0xFFF9801D;
			case MAGENTA -> 0xFFC74EBD;
			case LIGHT_BLUE -> 0xFF3AB3DA;
			case YELLOW -> 0xFFFED83D;
			case LIME -> 0xFF80C71F;
			case PINK -> 0xFFF38BAA;
			case GRAY -> 0xFF474F52;
			case LIGHT_GRAY -> 0xFF9D9D97;
			case CYAN -> 0xFF169C9C;
			case PURPLE -> 0xFF8932B8;
			case BLUE -> 0xFF3C44AA;
			case BROWN -> 0xFF835432;
			case GREEN -> 0xFF5E7C16;
			case RED -> 0xFFB02E26;
			case BLACK -> 0xFF3A3A44;
		};
	}
}
