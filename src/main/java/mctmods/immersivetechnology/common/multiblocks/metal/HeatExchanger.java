package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class HeatExchanger extends MachineTemplateMultiblock {
    public static final HeatExchanger INSTANCE = new HeatExchanger();

    public HeatExchanger() { super(Reference.rl("multiblocks/heat_exchanger"), () -> ShapeData.get(Reference.class, Reference.MODID, "heat_exchanger"), MultiblockRegistry.HEAT_EXCHANGER); }
}
