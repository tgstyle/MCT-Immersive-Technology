package mctmods.immersivetechnology.common.multiblocks.metal.logic;

import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.multiblock.MultiblockPOIHelper;
import com.immersiveconvergence.api.multiblock.PoIJSONSchema;
import com.immersiveconvergence.api.multiblock.ShapeData;
import com.immersiveconvergence.api.multiblock.blocks.util.RelativeBlockFace;
import java.util.List;
import net.minecraft.core.BlockPos;

public class RadiatorHorizontalLogic extends RadiatorBaseLogic {
    public static List<BlockPos> INPUT_FLUID_POIS;
    public static List<BlockPos> OUTPUT_FLUID_POIS;
    public static BlockPos REDSTONE_POI;
    public static List<BlockPos> COMPARATOR_POSITIONS;
    public static BlockPos SOUND_POI;
    private static RelativeBlockFace INPUT_FLUID_FACING;
    private static RelativeBlockFace OUTPUT_FLUID_FACING;

    static { ShapeData.readPois(Reference.class, Reference.MODID,"radiator_horizontal", RadiatorHorizontalLogic::loadPois); }

    @Override protected String shapeName() { return "radiator_horizontal"; }
    @Override protected List<BlockPos> inputPois() { return INPUT_FLUID_POIS; }
    @Override protected RelativeBlockFace inputFacing() { return INPUT_FLUID_FACING; }
    @Override protected RelativeBlockFace outputFacing() { return OUTPUT_FLUID_FACING; }
    @Override protected List<BlockPos> comparatorPositions() { return COMPARATOR_POSITIONS; }
    @Override protected BlockPos soundPoi() { return SOUND_POI; }
    @Override protected BlockPos redstonePoi() { return REDSTONE_POI; }
    @Override protected BlockPos columnPos(int offset, int depth, int sideStep) { return new BlockPos(offset, sideStep, depth); }

    @Override public List<BlockPos> getOutputPositions() { return OUTPUT_FLUID_POIS; }

    private static void loadPois(List<PoIJSONSchema> pois) {
        INPUT_FLUID_POIS = MultiblockPOIHelper.getPosList(pois, "fluid_input0");
        OUTPUT_FLUID_POIS = MultiblockPOIHelper.getPosList(pois, "fluid_output0");
        REDSTONE_POI = MultiblockPOIHelper.getPosList(pois, "redstone0").getFirst();
        COMPARATOR_POSITIONS = MultiblockPOIHelper.getPosList(pois, "comparator0");
        SOUND_POI = MultiblockPOIHelper.getPosList(pois, "sound0").getFirst();
        INPUT_FLUID_FACING = MultiblockPOIHelper.getFacing(pois, "fluid_input0");
        OUTPUT_FLUID_FACING = MultiblockPOIHelper.getFacing(pois, "fluid_output0");
    }
}
