package mctmods.immersivetechnology.client.integration.jei.boiler;

import mctmods.immersivetechnology.client.integration.jei.HeatText;
import mctmods.immersivetechnology.core.util.TranslationKey;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;

final class BoilerHeatText {
	private static final int BAR_CENTER = 136;

	private BoilerHeatText() { }

	static void draw(@Nonnull Minecraft minecraft, double heatPerTick, double targetHeat) {
		minecraft.fontRenderer.drawString(TranslationKey.KEYWORD_GENERATE.text() + " " + TranslationKey.GUI_BOILER_HEAT_PER_TICK.format(heatPerTick), 10, 5, HeatText.COLOR, true);
		HeatText.drawHeatLevel(minecraft, targetHeat, BAR_CENTER, 51);
	}
}
