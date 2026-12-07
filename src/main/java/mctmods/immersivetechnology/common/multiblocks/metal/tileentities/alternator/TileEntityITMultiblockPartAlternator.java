package mctmods.immersivetechnology.common.multiblocks.metal.tileentities.alternator;

import mctmods.immersivetechnology.common.ITContent;
import com.immersiveconvergence.api.multiblock.ShapeData;
import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.multiblocks.metal.types.BlockType_MetalMultiblock;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.util.ICUtils;

public class TileEntityITMultiblockPartAlternator extends MachineTemplateMultiblock<TileEntityAlternatorSlave> {
    public static TileEntityITMultiblockPartAlternator instance = new TileEntityITMultiblockPartAlternator();

    public TileEntityITMultiblockPartAlternator() { super("IT:Alternator", ShapeData.get(ImmersiveTechnology.MODID,"alternator"), ICUtils.stateOf(ITContent.blockMetalMultiblock, BlockType_MetalMultiblock.ALTERNATOR), ICUtils.stateOf(ITContent.blockMetalMultiblock, BlockType_MetalMultiblock.ALTERNATOR_SLAVE), 0.5, 1.5, 1.5, 4); }
}
