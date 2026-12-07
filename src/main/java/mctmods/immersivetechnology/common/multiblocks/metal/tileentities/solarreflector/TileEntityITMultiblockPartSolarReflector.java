package mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarreflector;

import mctmods.immersivetechnology.common.ITContent;
import com.immersiveconvergence.api.multiblock.ShapeData;
import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.multiblocks.metal.types.BlockType_MetalMultiblock;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.util.ICUtils;

public class TileEntityITMultiblockPartSolarReflector extends MachineTemplateMultiblock<TileEntitySolarReflectorSlave> {
    public static TileEntityITMultiblockPartSolarReflector instance = new TileEntityITMultiblockPartSolarReflector();

    public TileEntityITMultiblockPartSolarReflector() { super("IT:SolarReflector", ShapeData.get(ImmersiveTechnology.MODID,"solar_reflector"), ICUtils.stateOf(ITContent.blockMetalMultiblock, BlockType_MetalMultiblock.SOLAR_REFLECTOR), ICUtils.stateOf(ITContent.blockMetalMultiblock, BlockType_MetalMultiblock.SOLAR_REFLECTOR_SLAVE), 1.5, 2.5, 0.5, 8); }
}
