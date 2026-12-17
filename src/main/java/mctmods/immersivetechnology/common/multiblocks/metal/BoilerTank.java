package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.common.multiblocks.metal.logic.BoilerTankLogic;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.capability.HeatCapabilities;
import com.immersiveconvergence.api.multiblock.FormationCandidate;
import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;

public class BoilerTank extends MachineTemplateMultiblock {
    public static final BoilerTank INSTANCE = new BoilerTank();

    public BoilerTank() { super(Reference.rl("multiblocks/boiler_tank"), () -> ShapeData.get(Reference.class, Reference.MODID, "boiler_tank"), MultiblockRegistry.BOILER_TANK); }

    @Override protected List<TriggerPoint> getTriggerPoints() {
        List<TriggerPoint> points = new ArrayList<>();
        points.add(new TriggerPoint(getTriggerOffset(), Rotation.NONE));
        for (BlockPos symPos : ShapeData.get(Reference.class, Reference.MODID, "boiler_tank").symmetricTriggerOffsets) { points.add(new TriggerPoint(symPos, Rotation.CLOCKWISE_180)); }
        return points;
    }

    @Override @Nullable protected FormationCandidate preferredCandidate(Level world, List<FormationCandidate> candidates) { return FormationCandidate.preferFacing(world, candidates, BoilerTankLogic.HEAT_INPUT_POIS, BoilerTankLogic.HEAT_INPUT_FACING, HeatCapabilities.HEAT_PROVIDER_CAPABILITY); }
}
