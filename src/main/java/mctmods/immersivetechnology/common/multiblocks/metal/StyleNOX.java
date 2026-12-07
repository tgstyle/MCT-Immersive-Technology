package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.lib.Reference;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class StyleNOX extends MachineTemplateMultiblock {
    public static final StyleNOX INSTANCE = new StyleNOX();

    public StyleNOX() { super(Reference.rl("multiblocks/stylenox"), () -> ShapeData.get(Reference.class, Reference.MODID,"stylenox"), MultiblockRegistry.STYLENOX); }
}
