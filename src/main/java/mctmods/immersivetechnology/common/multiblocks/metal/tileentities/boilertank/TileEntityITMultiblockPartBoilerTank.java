package mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilertank;

import mctmods.immersivetechnology.common.ITContent;
import com.immersiveconvergence.api.multiblock.ShapeData;
import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.multiblocks.metal.types.BlockType_MetalMultiblock;

import com.immersiveconvergence.api.capability.IHeatProvider;
import com.immersiveconvergence.api.multiblock.FormationCandidate;
import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.util.ICUtils;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nullable;

public class TileEntityITMultiblockPartBoilerTank extends MachineTemplateMultiblock<TileEntityBoilerTankSlave> {
    public static TileEntityITMultiblockPartBoilerTank instance = new TileEntityITMultiblockPartBoilerTank();

    public TileEntityITMultiblockPartBoilerTank() { super("IT:BoilerTank", ShapeData.get(ImmersiveTechnology.MODID,"boiler_tank"), ICUtils.stateOf(ITContent.blockMetalMultiblock, BlockType_MetalMultiblock.BOILER_TANK), ICUtils.stateOf(ITContent.blockMetalMultiblock, BlockType_MetalMultiblock.BOILER_TANK_SLAVE), 0.9, 1.5, 3, 5.88); }

    @Override @Nullable protected FormationCandidate preferredCandidate(World world, List<FormationCandidate> candidates, @Nullable EntityPlayer player) { return FormationCandidate.preferFacing(world, candidates, pointsOfInterest, "heat_input0", (te, side) -> te instanceof IHeatProvider && ((IHeatProvider) te).providesHeatTo(side)); }
}
