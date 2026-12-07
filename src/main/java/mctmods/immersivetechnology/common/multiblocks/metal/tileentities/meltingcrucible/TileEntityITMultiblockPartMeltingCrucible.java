package mctmods.immersivetechnology.common.multiblocks.metal.tileentities.meltingcrucible;

import mctmods.immersivetechnology.common.ITContent;
import com.immersiveconvergence.api.multiblock.ShapeData;
import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.multiblocks.metal.types.BlockType_MetalMultiblock1;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.util.ICUtils;

public class TileEntityITMultiblockPartMeltingCrucible extends MachineTemplateMultiblock<TileEntityMeltingCrucibleSlave> {
    public static TileEntityITMultiblockPartMeltingCrucible instance = new TileEntityITMultiblockPartMeltingCrucible();

    public TileEntityITMultiblockPartMeltingCrucible() { super("IT:meltingCrucible", ShapeData.get(ImmersiveTechnology.MODID,"melting_crucible"), ICUtils.stateOf(ITContent.blockMetalMultiblock1, BlockType_MetalMultiblock1.MELTING_CRUCIBLE), ICUtils.stateOf(ITContent.blockMetalMultiblock1, BlockType_MetalMultiblock1.MELTING_CRUCIBLE_SLAVE), 1.5, 1.5, 1.5, 3.5); }
}
