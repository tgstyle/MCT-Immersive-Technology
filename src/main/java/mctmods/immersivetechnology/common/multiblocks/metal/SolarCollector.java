package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;

public class SolarCollector extends MachineTemplateMultiblock {
    public static final SolarCollector INSTANCE = new SolarCollector();

    public SolarCollector() { super(Reference.rl("multiblocks/solar_collector"), () -> ShapeData.get(Reference.class, Reference.MODID,"solar_collector"), MultiblockRegistry.SOLAR_COLLECTOR); }
}
