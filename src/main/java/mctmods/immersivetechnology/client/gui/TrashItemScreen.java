package mctmods.immersivetechnology.client.gui;

import mctmods.immersivetechnology.common.gui.TrashItemMenu;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.client.gui.BaseContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class TrashItemScreen extends BaseContainerScreen<TrashItemMenu> {
    public TrashItemScreen(TrashItemMenu menu, Inventory inv, Component title) {
        super(menu, inv, title, Reference.makeTextureLocation("single_item"));
        imageWidth = 176;
        imageHeight = 166;
        inventoryLabelY = imageHeight - 94;
    }
}
