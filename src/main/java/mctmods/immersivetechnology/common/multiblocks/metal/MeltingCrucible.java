package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.lib.Reference;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class MeltingCrucible extends MachineTemplateMultiblock {
    public static final MeltingCrucible INSTANCE = new MeltingCrucible();

    public MeltingCrucible() { super(Reference.rl("multiblocks/melting_crucible"), () -> ShapeData.get(Reference.class, Reference.MODID,"melting_crucible"), MultiblockRegistry.MELTING_CRUCIBLE); }
}
