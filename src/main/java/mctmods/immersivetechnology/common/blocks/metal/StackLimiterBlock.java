package mctmods.immersivetechnology.common.blocks.metal;

import mctmods.immersivetechnology.common.blocks.metal.logic.CommonValveBlockEntity;
import mctmods.immersivetechnology.common.blocks.metal.logic.StackLimiterBlockEntity;

import com.immersiveconvergence.api.block.ModEntityBlock;
import com.immersiveconvergence.api.block.ModProperties;
import com.immersiveconvergence.api.util.ICUtils;
import java.util.function.BiFunction;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

public class StackLimiterBlock extends ModEntityBlock<StackLimiterBlockEntity> {
    public static final IntegerProperty ROTATION = IntegerProperty.create("rotation", 0, 3);

    public StackLimiterBlock(BiFunction<BlockPos, BlockState, StackLimiterBlockEntity> makeEntity, Properties p) {
        super(makeEntity, p);
        registerDefaultState(stateDefinition.any()
                .setValue(CommonValveBlockEntity.OPEN, true)
                .setValue(BlockStateProperties.FACING, Direction.NORTH)
                .setValue(ModProperties.MIRRORED, false)
                .setValue(ROTATION, 0));
    }

    @Override protected void createBlockStateDefinition(@Nonnull StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(BlockStateProperties.FACING, ModProperties.MIRRORED, CommonValveBlockEntity.OPEN, ROTATION);
    }

    @Override public boolean canConnectRedstone(@Nonnull BlockState state, BlockGetter world, @Nonnull BlockPos pos, Direction side) { return true; }

    @Override public void neighborChanged(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Block fromBlock, @Nonnull BlockPos fromPos, boolean isMoving) {
        super.neighborChanged(state, level, pos, fromBlock, fromPos, isMoving);
        if (level.isClientSide) { return; }
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof CommonValveBlockEntity valve) { valve.updateRedstoneState(); }
    }

    @Override @Nonnull public InteractionResult useWithoutItem(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull BlockHitResult hit) {
        ItemStack heldItem = player.getMainHandItem();
        if (ICUtils.isHammer(heldItem)) { return InteractionResult.PASS; }
        if (level.isClientSide) { return InteractionResult.SUCCESS; }
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof CommonValveBlockEntity valve) {
            if (player.isCrouching()) { valve.redstoneMode = (byte) (valve.redstoneMode == 1 ? 2 : 1); valve.updateRedstoneState(); valve.efficientSetChanged(); }
            else {
                player.openMenu(valve, b -> b.writeBlockPos(pos));
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction facing = context.getClickedFace();
        int rotation = 0;
        if (facing.getAxis().isVertical()) {
            assert context.getPlayer() != null;
            float yRot = context.getPlayer().getYRot();
            rotation = Direction.fromYRot(yRot).get2DDataValue();
        }
        return defaultBlockState()
                .setValue(BlockStateProperties.FACING, facing)
                .setValue(ModProperties.MIRRORED, false)
                .setValue(CommonValveBlockEntity.OPEN, true)
                .setValue(ROTATION, rotation);
    }
}
