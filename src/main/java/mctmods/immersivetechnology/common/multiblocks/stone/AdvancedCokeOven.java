package mctmods.immersivetechnology.common.multiblocks.stone;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;

public class AdvancedCokeOven extends MachineTemplateMultiblock {
    public static final AdvancedCokeOven INSTANCE = new AdvancedCokeOven();

    public AdvancedCokeOven() { super(Reference.rl("multiblocks/advanced_coke_oven"), () -> ShapeData.get(Reference.class, Reference.MODID, "advanced_coke_oven"), MultiblockRegistry.ADVANCED_COKE_OVEN); }
}
