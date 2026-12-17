package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;


public class Co2Collector extends MachineTemplateMultiblock {
    public static final Co2Collector INSTANCE = new Co2Collector();

    public Co2Collector() { super(Reference.rl("multiblocks/co2_collector"), () -> ShapeData.get(Reference.class, Reference.MODID,"co2_collector"), MultiblockRegistry.CO2_COLLECTOR); }
}
