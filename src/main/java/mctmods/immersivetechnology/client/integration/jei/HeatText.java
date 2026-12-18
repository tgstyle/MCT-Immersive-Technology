package mctmods.immersivetechnology.client.integration.jei;

import mctmods.immersivetechnology.core.util.TranslationKey;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;

public final class HeatText {
	public static final int COLOR = 0x8B8B8B;

	private HeatText() { }

	public static void drawHeatLevel(@Nonnull Minecraft minecraft, double heat, int centerX, int y) {
		drawCentered(minecraft, TranslationKey.KEYWORD_HEAT_LEVEL.text() + ":", centerX, y);
		drawCentered(minecraft, String.valueOf((int)heat), centerX, y + 10);
	}

	private static void drawCentered(@Nonnull Minecraft minecraft, String text, int centerX, int y) {
		int left = centerX - minecraft.fontRenderer.getStringWidth(text) / 2;
		minecraft.fontRenderer.drawString(text, left, y, COLOR, true);
	}
}
