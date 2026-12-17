package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class SteamTurbine extends MachineTemplateMultiblock {
    public static final SteamTurbine INSTANCE = new SteamTurbine();

    public SteamTurbine() { super(Reference.rl("multiblocks/steam_turbine"), () -> ShapeData.get(Reference.class, Reference.MODID,"steam_turbine"), MultiblockRegistry.STEAM_TURBINE); }
}
