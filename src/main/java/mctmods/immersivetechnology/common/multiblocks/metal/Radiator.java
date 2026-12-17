package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;

public class Radiator extends MachineTemplateMultiblock {
    public static final Radiator INSTANCE = new Radiator();

    public Radiator() { super(Reference.rl("multiblocks/radiator"), () -> ShapeData.get(Reference.class, Reference.MODID, "radiator"), MultiblockRegistry.RADIATOR); }
}
