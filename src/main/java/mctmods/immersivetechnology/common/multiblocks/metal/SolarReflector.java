package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.common.multiblocks.metal.logic.SolarReflectorLogic;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;
import mctmods.immersivetechnology.core.util.solarregistry.SolarRegistry;

import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;
import com.immersiveconvergence.api.multiblock.blocks.util.MultiblockOrientation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;

public class SolarReflector extends MachineTemplateMultiblock {
    public static final SolarReflector INSTANCE = new SolarReflector();

    public SolarReflector() { super(Reference.rl("multiblocks/solar_reflector"), () -> ShapeData.get(Reference.class, Reference.MODID, "solar_reflector"), MultiblockRegistry.SOLAR_REFLECTOR); }

    @Override public void disassemble(Level world, BlockPos origin, boolean mirrored, Direction clickDirectionAtCreation) {
        MultiblockOrientation orientation = new MultiblockOrientation(clickDirectionAtCreation, mirrored);
        BlockPos base = origin.offset(orientation.getAbsoluteOffset(SolarReflectorLogic.LINK_POI));
        SolarRegistry.unregisterReflector(world, base);
        super.disassemble(world, origin, mirrored, clickDirectionAtCreation);
    }
}
