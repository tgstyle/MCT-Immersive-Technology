package mctmods.immersivetechnology.client.gui;

import mctmods.immersivetechnology.common.gui.AdvancedCokeOvenMenu;
import mctmods.immersivetechnology.core.util.Reference;

import com.google.common.collect.ImmutableList;
import com.immersiveconvergence.api.client.gui.BaseContainerScreen;
import com.immersiveconvergence.api.client.gui.GuiFluidArea;
import com.immersiveconvergence.api.client.gui.GuiInfoArea;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;

public class AdvancedCokeOvenScreen extends BaseContainerScreen<AdvancedCokeOvenMenu> {
    private static final ResourceLocation TEXTURE = Reference.makeTextureLocation("advanced_coke_oven");

    public AdvancedCokeOvenScreen(AdvancedCokeOvenMenu container, Inventory inventoryPlayer, Component title) { super(container, inventoryPlayer, title, TEXTURE); }

    @Override protected void drawContainerBackgroundPre(@Nonnull GuiGraphics graphics) {
        int processMax = menu.getMaxProcessTime();
        int process = menu.getRemainingProcessTime();
        if (processMax > 0 && process > 0) {
            int k = Mth.clamp(13 * process / processMax, 0, 13);
            graphics.blit(TEXTURE, leftPos + 59, topPos + 36 + 13 - k, 176, 12 + (13 - k), 14, k + 1);
        }
    }

    @Override @Nonnull protected List<GuiInfoArea> makeInfoAreas() { return ImmutableList.of(new GuiFluidArea(menu.tanks.output(), new Rect2i(leftPos + 129, topPos + 20, 16, 47), 176, 31, 20, 51, TEXTURE)); }
}
