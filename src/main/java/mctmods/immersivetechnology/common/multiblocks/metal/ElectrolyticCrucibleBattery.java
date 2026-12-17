package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class ElectrolyticCrucibleBattery extends MachineTemplateMultiblock {
    public static final ElectrolyticCrucibleBattery INSTANCE = new ElectrolyticCrucibleBattery();

    public ElectrolyticCrucibleBattery() { super(Reference.rl("multiblocks/electrolytic_crucible_battery"), () -> ShapeData.get(Reference.class, Reference.MODID,"electrolytic_crucible_battery"), MultiblockRegistry.ELECTROLYTIC_CRUCIBLE_BATTERY); }
}
