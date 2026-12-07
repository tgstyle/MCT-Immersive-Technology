package mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steamturbine;

import mctmods.immersivetechnology.common.ITContent;
import com.immersiveconvergence.api.multiblock.ShapeData;
import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.multiblocks.metal.types.BlockType_MetalMultiblock;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.util.ICUtils;

public class TileEntityITMultiblockPartSteamTurbine extends MachineTemplateMultiblock<TileEntitySteamTurbineSlave> {
    public static TileEntityITMultiblockPartSteamTurbine instance = new TileEntityITMultiblockPartSteamTurbine();

    public TileEntityITMultiblockPartSteamTurbine() { super("IT:SteamTurbine", ShapeData.get(ImmersiveTechnology.MODID,"steam_turbine"), ICUtils.stateOf(ITContent.blockMetalMultiblock, BlockType_MetalMultiblock.STEAM_TURBINE), ICUtils.stateOf(ITContent.blockMetalMultiblock, BlockType_MetalMultiblock.STEAM_TURBINE_SLAVE), 2.7, 2.1, 3.2, 8.7); }
}
