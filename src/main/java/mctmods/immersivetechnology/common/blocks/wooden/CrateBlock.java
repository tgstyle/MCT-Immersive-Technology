package mctmods.immersivetechnology.common.blocks.wooden;

import mctmods.immersivetechnology.common.blocks.wooden.logic.CrateBlockEntity;

import com.immersiveconvergence.api.block.ModEntityBlock;
import java.util.function.BiFunction;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class CrateBlock extends ModEntityBlock<CrateBlockEntity> {
    public CrateBlock(BiFunction<BlockPos, BlockState, CrateBlockEntity> beFactory, Properties p) { super(beFactory, p); }

    @Override public void setPlacedBy(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState state, LivingEntity placer, @Nonnull ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack); if (!level.isClientSide) { CrateBlockEntity be = (CrateBlockEntity) level.getBlockEntity(pos); if (be != null) { be.onBEPlaced(stack); } }
    }
}
