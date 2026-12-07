package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.lib.Reference;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class Alternator extends MachineTemplateMultiblock {
    public static final Alternator INSTANCE = new Alternator();

    public Alternator() { super(Reference.rl("multiblocks/alternator"), () -> ShapeData.get(Reference.class, Reference.MODID,"alternator"), MultiblockRegistry.ALTERNATOR); }
}
