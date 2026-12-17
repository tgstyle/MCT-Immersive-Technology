package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class Distiller extends MachineTemplateMultiblock {
    public static final Distiller INSTANCE = new Distiller();

    public Distiller() { super(Reference.rl("multiblocks/distiller"), () -> ShapeData.get(Reference.class, Reference.MODID,"distiller"), MultiblockRegistry.DISTILLER); }
}
