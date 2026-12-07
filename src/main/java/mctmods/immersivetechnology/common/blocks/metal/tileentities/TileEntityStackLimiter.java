package mctmods.immersivetechnology.common.blocks.metal.tileentities;


import mctmods.immersivetechnology.common.gui.ITGUI;
import mctmods.immersivetechnology.common.tileentities.TileEntityCommonValve;
import mctmods.immersivetechnology.common.util.TranslationKey;

import com.immersiveconvergence.api.util.ICUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.EmptyHandler;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class TileEntityStackLimiter extends TileEntityCommonValve implements IItemHandler {

	public TileEntityStackLimiter() {
		super(TranslationKey.OVERLAY_OSD_STACK_LIMITER_NORMAL_FIRST_LINE,
				TranslationKey.OVERLAY_OSD_STACK_LIMITER_SNEAKING_FIRST_LINE,
				TranslationKey.OVERLAY_OSD_STACK_LIMITER_SNEAKING_SECOND_LINE,
				ITGUI.GUIID_Stack_Limiter);
	}

	@Override public boolean hasCapability(@Nonnull Capability<?> capability, @Nullable EnumFacing facing) {
		return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY
				&& (facing == null || facing.getAxis() == this.facing.getAxis());
	}

	@SuppressWarnings("unchecked") @Override @Nullable public <T> T getCapability(@Nonnull Capability<T> capability, @Nullable EnumFacing facing) {
		if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
			if (facing == this.facing) { return (T)this; }
			else if (facing == this.facing.getOpposite() || facing == null) { return (T)EmptyHandler.INSTANCE; }
		}
		return super.getCapability(capability, facing);
	}

	boolean busy = false;

	public IItemHandler getDestination() {
		return ICUtils.getNeighborCapability(world, pos, facing.getOpposite(), CapabilityItemHandler.ITEM_HANDLER_CAPABILITY);
	}

	@Override public int getSlots() {
		IItemHandler dest = getDestination();
		if (dest == null) { return 0; }
		return dest.getSlots();
	}

	@Override @Nonnull public ItemStack getStackInSlot(int slot) {
		IItemHandler dest = getDestination();
		if (dest == null) { return ItemStack.EMPTY; }
		return dest.getStackInSlot(slot);
	}

	@Override @Nonnull public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
		if (busy) { return stack; }
		IItemHandler destination = getDestination();
		if (destination == null) { return stack; }
		int canAccept = stack.getCount();
		canAccept = timeLimit != -1 ? Math.min(Math.max(timeLimit - longToInt(acceptedAmount), 0), canAccept) : canAccept;
		canAccept = keepSize != -1 ? Math.min(Math.max(keepSize - getInventoryFill(destination, stack), 0), canAccept) : canAccept;
		canAccept = packetLimit != -1 ? Math.min(canAccept, packetLimit) : canAccept;
		canAccept = scaleByRedstone(canAccept);
		if (canAccept == 0) { return stack; }
		ItemStack toInsert = stack.copy();
		toInsert.setCount(canAccept);
		busy = true;
		ItemStack destRemainder = destination.insertItem(slot, toInsert, simulate);
		busy = false;
		int actuallyInserted = canAccept - (destRemainder.isEmpty() ? 0 : destRemainder.getCount());
		if (!simulate) {
			acceptedAmount += actuallyInserted;
			packets++;
		}
		int notInserted = stack.getCount() - actuallyInserted;
		if (notInserted <= 0) { return ItemStack.EMPTY; }
		else {
			ItemStack ret = stack.copy();
			ret.setCount(notInserted);
			return ret;
		}
	}

	public int getInventoryFill(IItemHandler dest, ItemStack stack) {
		int count = 0;
		for (int i = 0; i < dest.getSlots(); i++) {
			ItemStack inSlot = dest.getStackInSlot(i);
			if (inSlot.isItemEqual(stack)) { count += inSlot.getCount(); }
		}
		return count;
	}

	@Override @Nonnull public ItemStack extractItem(int slot, int amount, boolean simulate) { return ItemStack.EMPTY; }

	@Override public int getSlotLimit(int slot) {
		IItemHandler dest = getDestination();
		if (dest == null) { return 0; }
		return dest.getSlotLimit(slot);
	}

	@Override public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
		IItemHandler dest = getDestination();
		if (dest == null) { return false; }
		return dest.isItemValid(slot, stack);
	}
}
