package mctmods.immersivetechnology.common.multiblocks.metal;

import mctmods.immersivetechnology.common.multiblocks.metal.logic.SolarMelterLogic;
import mctmods.immersivetechnology.core.network.OSDSyncBlock;
import mctmods.immersivetechnology.core.network.PacketHandler;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;
import mctmods.immersivetechnology.core.util.TranslationKey;
import mctmods.immersivetechnology.core.util.solarregistry.SolarRegistry;

import com.immersiveconvergence.api.block.ModProperties;
import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.ShapeData;
import com.immersiveconvergence.api.multiblock.blocks.util.MultiblockOrientation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class SolarMelter extends MachineTemplateMultiblock {
    public static final SolarMelter INSTANCE = new SolarMelter();

    public SolarMelter() { super(Reference.rl("multiblocks/solar_melter"), () -> ShapeData.get(Reference.class, Reference.MODID, "solar_melter"), MultiblockRegistry.SOLAR_MELTER); }

    @Override public boolean createStructure(Level world, BlockPos pos, Direction side, Player player) {
        if (world.isClientSide) { return false; }
        boolean formed = super.createStructure(world, pos, side, player);
        if (formed) {
            BlockState placed = world.getBlockState(pos);
            Direction front = placed.hasProperty(BlockStateProperties.HORIZONTAL_FACING) ? placed.getValue(BlockStateProperties.HORIZONTAL_FACING) : side.getOpposite();
            boolean mirrored = placed.hasProperty(ModProperties.MIRRORED) && placed.getValue(ModProperties.MIRRORED);
            MultiblockOrientation orientation = new MultiblockOrientation(front, mirrored);
            BlockPos origin = pos.subtract(orientation.getAbsoluteOffset(getTriggerOffset()));
            BlockPos base = origin.offset(orientation.getAbsoluteOffset(SolarMelterLogic.LINK_POI));
            SolarRegistry.RegisterResult result = SolarRegistry.registerTower(world, base);
            if (!result.success) {
                TranslationKey key = result.vertical ? TranslationKey.SOLAR_VERTICAL_STACK : TranslationKey.SOLAR_TOO_CLOSE;
                int dist = result.vertical ? -1 : result.requiredMove;
                PacketHandler.CHANNEL.sendToPlayer(player, new OSDSyncBlock(key.name(), dist));
                disassemble(world, origin, mirrored, front);
                return false;
            }
        }
        return formed;
    }

    @Override public void disassemble(Level world, BlockPos origin, boolean mirrored, Direction clickDirectionAtCreation) {
        MultiblockOrientation orientation = new MultiblockOrientation(clickDirectionAtCreation, mirrored);
        BlockPos base = origin.offset(orientation.getAbsoluteOffset(SolarMelterLogic.LINK_POI));
        SolarRegistry.unregisterTower(world, base);
        super.disassemble(world, origin, mirrored, clickDirectionAtCreation);
    }
}
