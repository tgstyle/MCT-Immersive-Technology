package mctmods.immersivetechnology.common.gui;

import mctmods.immersivetechnology.common.blocks.connectors.tileentities.TileEntityTimer;

import com.immersiveconvergence.api.gui.ICContainerBase;
import com.immersiveconvergence.api.gui.ICContainerSlots;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;

public class ContainerTimer extends ICContainerBase<TileEntityTimer> {

	public ContainerTimer(InventoryPlayer inventoryPlayer, TileEntityTimer tile) {
		super(inventoryPlayer, tile);
		for (Slot slot : ICContainerSlots.playerInventorySlots(inventoryPlayer, 85)) { addSlotToContainer(slot); }
	}
}
