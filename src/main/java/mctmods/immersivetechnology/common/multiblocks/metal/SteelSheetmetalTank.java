package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class SteelSheetmetalTank extends MachineTemplateMultiblock {
    public static final SteelSheetmetalTank INSTANCE = new SteelSheetmetalTank();

    public SteelSheetmetalTank() { super(Reference.rl("multiblocks/steel_sheetmetal_tank"), () -> ShapeData.get(Reference.class, Reference.MODID,"steel_sheetmetal_tank"), MultiblockRegistry.STEEL_SHEETMETAL_TANK); }
}
