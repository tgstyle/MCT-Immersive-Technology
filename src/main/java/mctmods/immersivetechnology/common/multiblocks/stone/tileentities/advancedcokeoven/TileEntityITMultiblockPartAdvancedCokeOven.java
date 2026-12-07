package mctmods.immersivetechnology.common.multiblocks.stone.tileentities.advancedcokeoven;

import mctmods.immersivetechnology.common.ITContent;
import com.immersiveconvergence.api.multiblock.ShapeData;
import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.multiblocks.stone.types.BlockType_StoneMultiblock;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.util.ICUtils;

public class TileEntityITMultiblockPartAdvancedCokeOven extends MachineTemplateMultiblock<TileEntityAdvancedCokeOvenSlave> {
    public static TileEntityITMultiblockPartAdvancedCokeOven instance = new TileEntityITMultiblockPartAdvancedCokeOven();

    public TileEntityITMultiblockPartAdvancedCokeOven() { super("IT:AdvancedCokeOven", ShapeData.get(ImmersiveTechnology.MODID,"advanced_coke_oven"), ICUtils.stateOf(ITContent.blockStoneMultiblock, BlockType_StoneMultiblock.ADVANCED_COKE_OVEN), ICUtils.stateOf(ITContent.blockStoneMultiblock, BlockType_StoneMultiblock.ADVANCED_COKE_OVEN_SLAVE), 0.5, 1.5, 1.5, 4); }
}
