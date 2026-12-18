package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.core.util.Reference;
import mctmods.immersivetechnology.core.util.TranslationKey;

import javax.annotation.Nonnull;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.helpers.IGuiHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

final class SolarPanel {
    private static final ResourceLocation TEXTURE = Reference.makeTextureLocation("solar_tower_jei");
    private final IDrawableStatic background;
    private final IDrawableStatic tankOverlay;

    SolarPanel(@Nonnull IGuiHelper helper) {
        background = helper.drawableBuilder(TEXTURE, 0, 0, 176, 77).setTextureSize(256, 256).addPadding(0, 12, 0, 0).build();
        tankOverlay = helper.drawableBuilder(TEXTURE, 177, 31, 20, 51).setTextureSize(256, 256).build();
    }

    @Nonnull IDrawableStatic background() { return background; }

    void draw(@Nonnull GuiGraphics guiGraphics, @Nonnull TranslationKey timeKey, int ticks, int amount, @Nonnull TranslationKey tempKey, double temperature) {
        background.draw(guiGraphics, 0, 0);
        tankOverlay.draw(guiGraphics, 100, 19);
        tankOverlay.draw(guiGraphics, 124, 19);
        Font font = Minecraft.getInstance().font;
        guiGraphics.drawString(font, Component.translatable(timeKey.getLocation(), ticks, amount), 21, 4, 0xAAAAAA, true);
        Component temp = Component.translatable(tempKey.getLocation(), (int) temperature);
        guiGraphics.drawString(font, temp, (background.getWidth() - font.width(temp)) / 2, background.getHeight() - 9, 0x404040, false);
    }
}
