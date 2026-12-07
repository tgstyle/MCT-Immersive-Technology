package mctmods.immersivetechnology.common.gui;

import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solartower.TileEntitySolarTowerMaster;

import com.immersiveconvergence.api.gui.ICContainerBase;
import com.immersiveconvergence.api.gui.ICContainerSlots;
import com.immersiveconvergence.api.gui.ICSlot;
import com.immersiveconvergence.api.util.ICUtils;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;

public class ContainerSolarTower extends ICContainerBase<TileEntitySolarTowerMaster> {
	public ContainerSolarTower(InventoryPlayer inventoryPlayer, TileEntitySolarTowerMaster tile) {
		super(inventoryPlayer, tile);

		slotCount = TileEntitySolarTowerMaster.slotCount;
		final TileEntitySolarTowerMaster tileF = tile;
		this.addSlotToContainer(new ICSlot.FluidContainer(this, this.inv, 0, 80, 17, 2) {
			@Override public boolean isItemValid(@Nonnull ItemStack itemStack) { return ICUtils.acceptsMatchingFluid(itemStack, tileF.tanks[0]); }
		});
		this.addSlotToContainer(new ICSlot.Output(this, this.inv, 1, 80, 53));
		this.addSlotToContainer(new ICSlot.FluidContainer(this, this.inv, 2, 148, 17, 0) {
			@Override public boolean isItemValid(@Nonnull ItemStack itemStack) { return super.isItemValid(itemStack) || itemStack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, null); }
		});
		this.addSlotToContainer(new ICSlot.Output(this, this.inv, 3, 148, 53));

		for (Slot slot : ICContainerSlots.playerInventorySlots(inventoryPlayer, 85)) { addSlotToContainer(slot); }
	}
}
