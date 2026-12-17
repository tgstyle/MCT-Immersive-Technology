package mctmods.immersivetechnology.common.multiblocks.stone;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class CoolingTower extends MachineTemplateMultiblock {
    public static final CoolingTower INSTANCE = new CoolingTower();

    public CoolingTower() { super(Reference.rl("multiblocks/cooling_tower"), () -> ShapeData.get(Reference.class, Reference.MODID,"cooling_tower"), MultiblockRegistry.COOLING_TOWER); }
}
