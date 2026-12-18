package mctmods.immersivetechnology.client.integration.jei;

import mctmods.immersivetechnology.core.util.TranslationKey;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

public final class JeiHeatText {
    public static final int COLOR = 0x8B8B8B;
    private static final int BOILER_BAR_CENTER = 136;
    private static final int BOILER_TEXT_X = 102;
    private static final int BOILER_TEXT_Y = 8;
    private static final int BOILER_TEXT_WIDTH = 66;

    private JeiHeatText() { }

    public static void drawBoiler(GuiGraphics graphics, double heatPerTick, double targetHeat) {
        Font font = Minecraft.getInstance().font;
        int lineY = BOILER_TEXT_Y;
        for (FormattedCharSequence line : font.split(Component.literal(TranslationKey.GUI_GENERATE.text() + " " + TranslationKey.GUI_BOILER_HEAT_PER_TICK.format(heatPerTick)), BOILER_TEXT_WIDTH)) {
            graphics.drawString(font, line, BOILER_TEXT_X, lineY, COLOR, true);
            lineY += font.lineHeight;
        }
        drawHeatLevel(graphics, font, targetHeat, BOILER_BAR_CENTER, 51);
    }

    public static void drawHeatLevel(GuiGraphics graphics, Font font, double heat, int centerX, int y) {
        drawCentered(graphics, font, TranslationKey.GUI_TEMPERATURE.text() + ":", centerX, y);
        drawCentered(graphics, font, String.valueOf((int) heat), centerX, y + 10);
    }

    private static void drawCentered(GuiGraphics graphics, Font font, String text, int centerX, int y) { graphics.drawString(font, text, centerX - font.width(text) / 2, y, COLOR, true); }
}
