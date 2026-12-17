package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class GasTurbine extends MachineTemplateMultiblock {
    public static final GasTurbine INSTANCE = new GasTurbine();

    public GasTurbine() { super(Reference.rl("multiblocks/gas_turbine"), () -> ShapeData.get(Reference.class, Reference.MODID,"gas_turbine"), MultiblockRegistry.GAS_TURBINE); }
}
