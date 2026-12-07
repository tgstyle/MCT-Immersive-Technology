package mctmods.immersivetechnology.common.blocks.metal;


import mctmods.immersivetechnology.common.blocks.BlockITTileProvider;
import mctmods.immersivetechnology.common.blocks.metal.tileentities.TileEntityAdvancedCokeOvenBaseheater;
import mctmods.immersivetechnology.common.blocks.metal.tileentities.TileEntityHeatCreative;
import mctmods.immersivetechnology.common.blocks.metal.tileentities.TileEntityRotorCreative;
import mctmods.immersivetechnology.common.blocks.metal.types.BlockType_MetalDevice;

import com.immersiveconvergence.api.block.ICItemBlockBase;
import com.immersiveconvergence.api.block.ICProperties;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;

public class BlockMetalDevice extends BlockITTileProvider<BlockType_MetalDevice> {

    public BlockMetalDevice() {
        super("metal_device", Material.IRON, PropertyEnum.create("type", BlockType_MetalDevice.class), ICItemBlockBase.class, ICProperties.FACING_ALL, ICProperties.MULTIBLOCKSLAVE, ICProperties.BOOLEANS[0], ICProperties.DYNAMICRENDER, ICProperties.TILEENTITY_PASSTHROUGH);
        this.setHardness(3.0F);
        this.setResistance(15.0F);
        lightOpacity = 0;
        this.setAllNotNormalBlock();
    }

    @Override public boolean useCustomStateMapper() { return true; }

    @Override @Nonnull public String getCustomStateMapping(int meta, boolean itemBlock) {
        switch (BlockType_MetalDevice.values()[meta]) {
            case ADVANCED_COKE_OVEN_BASEHEATER: { return "advanced_coke_oven_baseheater"; }
            case ROTOR_CREATIVE: { return "rotor_creative"; }
            case HEAT_CREATIVE: { return "heat_creative"; }
        }
        return "";
    }

    @Override public boolean canITBlockBePlaced(World world, BlockPos pos, IBlockState newState, EnumFacing side, float hitX, float hitY, float hitZ, EntityPlayer player, ItemStack stack) {
        if (stack.getItemDamage() == BlockType_MetalDevice.ADVANCED_COKE_OVEN_BASEHEATER.getMeta()) {
            EnumFacing f = EnumFacing.fromAngle(player.rotationYaw);
            if (f.getAxis() == Axis.Z) { return world.getBlockState(pos.add(1, 0, 0)).getBlock().isReplaceable(world, pos.add(1, 0, 0)) && world.getBlockState(pos.add(-1, 0, 0)).getBlock().isReplaceable(world, pos.add(-1, 0, 0)); }
            return world.getBlockState(pos.add(0, 0, 1)).getBlock().isReplaceable(world, pos.add(0, 0, 1))
                    && world.getBlockState(pos.add(0, 0, -1)).getBlock().isReplaceable(world, pos.add(0, 0, -1));
        }
        return true;
    }

    @Override public boolean allowHammerHarvest(IBlockState state) { return true; }

    @Override public TileEntity createBasicTE(World worldIn, BlockType_MetalDevice type) {
        switch (type) {
            case ADVANCED_COKE_OVEN_BASEHEATER: { return new TileEntityAdvancedCokeOvenBaseheater(); }
            case ROTOR_CREATIVE: { return new TileEntityRotorCreative(); }
            case HEAT_CREATIVE: { return new TileEntityHeatCreative(); }
        }
        return null;
    }
}
