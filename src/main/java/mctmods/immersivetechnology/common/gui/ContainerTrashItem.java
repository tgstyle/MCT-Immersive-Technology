package mctmods.immersivetechnology.common.gui;

import mctmods.immersivetechnology.common.blocks.metal.tileentities.TileEntityTrashItem;

import com.immersiveconvergence.api.gui.ICContainerBase;
import com.immersiveconvergence.api.gui.ICContainerSlots;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerTrashItem extends ICContainerBase<TileEntityTrashItem> {

	public ContainerTrashItem(InventoryPlayer inventoryPlayer, TileEntityTrashItem tile) {
		super(inventoryPlayer, tile);
		this.addSlotToContainer(new Slot(tile.inv, 0, 80, 34));
		for (Slot slot : ICContainerSlots.playerInventorySlots(inventoryPlayer, 85)) { addSlotToContainer(slot); }
	}

	@Override @Nonnull public ItemStack transferStackInSlot(@Nonnull EntityPlayer playerIn, int index) {
		Slot slot = getSlot(index);
		if (slot.getHasStack()) {
			tile.insertItem(0, slot.getStack(), false);
			slot.putStack(ItemStack.EMPTY);
		}
		return ItemStack.EMPTY;
	}
}
