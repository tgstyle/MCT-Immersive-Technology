package mctmods.immersivetechnology.common.multiblocks.metal.tileentities.alternator;

import com.immersiveconvergence.api.multiblock.ShapeData;
import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.recipes.DummyRecipe;
import mctmods.immersivetechnology.common.util.ITUtils;
import mctmods.immersivetechnology.core.config.Config.ITConfig.Multiblocks;

import com.immersiveconvergence.api.block.ICSideConfig;
import com.immersiveconvergence.api.capability.IMechanicalEnergyConsumer;
import com.immersiveconvergence.api.client.MechanicalEnergyAnimation;
import com.immersiveconvergence.api.crafting.ICMultiblockRecipe;
import com.immersiveconvergence.api.energy.ICFluxWrapper;
import com.immersiveconvergence.api.energy.IICInternalFluxHandler;
import com.immersiveconvergence.api.multiblock.GenericShape;
import com.immersiveconvergence.api.multiblock.ICBlockInterfaces;
import com.immersiveconvergence.api.multiblock.ICBlockInterfaces.IComparatorOverride;
import com.immersiveconvergence.api.multiblock.ICTickingRegistry;
import com.immersiveconvergence.api.multiblock.TileEntityTemplateMultiblock;
import com.immersiveconvergence.api.util.ICFluxStorage;
import java.util.Objects;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;

public class TileEntityAlternatorSlave extends TileEntityTemplateMultiblock<TileEntityAlternatorSlave, ICMultiblockRecipe, TileEntityAlternatorMaster>
        implements IMechanicalEnergyConsumer, IICInternalFluxHandler, ICBlockInterfaces.IBlockBounds,
        ICBlockInterfaces.ICollisionBounds, ICBlockInterfaces.ISelectionBounds, IComparatorOverride {

    public TileEntityAlternatorSlave() {
        super(TileEntityITMultiblockPartAlternator.instance, 0, false);
    }

    @Override public void readCustomNBT(@Nonnull NBTTagCompound nbt, boolean descPacket) { super.readCustomNBT(nbt, descPacket); }

    @Override public void writeCustomNBT(@Nonnull NBTTagCompound nbt, boolean descPacket) { super.writeCustomNBT(nbt, descPacket); }

    @Override public void update() {
        if (!formed) { return; }
        if (isDummy()) { ICTickingRegistry.removeFromTicking(this); }
        super.update();
    }

    @Override public boolean isDummy() { return true; }

    @Override public TileEntityAlternatorMaster master() { return resolveMaster(TileEntityAlternatorMaster.class); }

    @Override protected GenericShape getShapeGetter() { return ShapeData.get(ImmersiveTechnology.MODID,"alternator"); }

    @Override protected boolean useMirroredShape() { return false; }

    @Override public NonNullList<ItemStack> getInventory() { return null; }

    @Override public boolean isStackValid(int slot, ItemStack stack) { return false; }

    @Override public int getSlotLimit(int slot) { return 0; }

    @Override @Nonnull public IFluidTank[] getInternalTanks() { return new IFluidTank[0]; }

    @Override @Nonnull public int[] getOutputTanks() { return ITUtils.EMPTY_INT_ARRAY; }

    @Override protected boolean canFillTankFrom(int iTank, @Nonnull EnumFacing side, @Nonnull FluidStack resource, BlockPos position) { return false; }

    @Override protected boolean canDrainTankFrom(int iTank, @Nonnull EnumFacing side, BlockPos position) { return false; }

    @Override @Nonnull protected IFluidTank[] getAccessibleFluidTanks(EnumFacing side, BlockPos position) { return new IFluidTank[0]; }

    @Override @Nonnull protected ICMultiblockRecipe readRecipeFromNBT(@Nonnull NBTTagCompound tag) { return DummyRecipe.loadFromNBT(tag); }

    @Override public boolean hasCapability(@Nonnull Capability<?> capability, @Nullable EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY && facing != null) {
            TileEntityAlternatorMaster m = master();
            if (m != null && formed) { return m.isEnergyPosition(facing, posInMultiblock()); }
        }
        return super.hasCapability(capability, facing);
    }

    @SuppressWarnings("unchecked") @Override @Nullable public <T> T getCapability(@Nonnull Capability<T> capability, @Nullable EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY && facing != null) {
            TileEntityAlternatorMaster m = master();
            if (m != null && formed && m.isEnergyPosition(facing, posInMultiblock())) { return (T)new ICFluxWrapper(this, facing); }
        }
        return super.getCapability(capability, facing);
    }

    @Override @Nonnull public ICFluxStorage getStorage() { return master() == null ? new ICFluxStorage(0) : Objects.requireNonNull(master()).energyStorage; }

    @Override @Nonnull public ICSideConfig getSideConfig(@Nullable EnumFacing facing) { return formed && master() != null && Objects.requireNonNull(master()).isEnergyPosition(facing, posInMultiblock()) ? ICSideConfig.OUTPUT : ICSideConfig.NONE; }

    @Override public boolean isValid() { return formed; }

    @Override public boolean isMechanicalEnergyReceiver(EnumFacing facing) { return master() != null && Objects.requireNonNull(master()).isMechanicalEnergyReceiver(facing, posInMultiblock()); }

    @Override public int getSpeed() { return master() == null ? 0 : Objects.requireNonNull(master()).speed; }

    @Override public int getMaxSpeed() { return TileEntityAlternatorMaster.maxSpeed(); }

    @Override public int getEffectiveMaxSpeed() { return master() == null ? TileEntityAlternatorMaster.maxSpeed() : Objects.requireNonNull(master()).effectiveMaxSpeed; }

    @Override public double getMass() { return Multiblocks.alternator.alternator_baseMass; }

    @Override public double getFriction() { return Multiblocks.alternator.alternator_friction; }

    @Override public MechanicalEnergyAnimation getAnimation() { return master() == null ? null : Objects.requireNonNull(master()).animation; }

    @Override public int getComparatorInputOverride() { return master() == null || !isComparatorPos() ? 0 : Objects.requireNonNull(master()).comparatorValue(); }
}
