package mctmods.immersivetechnology.common.blocks.metal.logic;

import mctmods.immersivetechnology.core.config.ClientConfig;
import mctmods.immersivetechnology.core.util.TranslationKey;

import com.immersiveconvergence.api.block.OSDBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import javax.annotation.Nonnull;

public abstract class CommonOSDBlockEntity extends OSDBlockEntity {
    protected CommonOSDBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) { super(type, pos, state); }

    abstract public TranslationKey text();

    @Override protected boolean perTick() { return ClientConfig.perTickTrashCans; }

    @Override protected void readRegistryNBT(@Nonnull CompoundTag nbt, @Nonnull HolderLookup.Provider registries) {}

    @Override protected void writeRegistryNBT(@Nonnull CompoundTag nbt, @Nonnull HolderLookup.Provider registries) {}

    @Override public Component[] getOverlayText(@Nonnull Player player, @Nonnull HitResult mop, boolean hammer) {
        if (level == null) { return new Component[0]; }
        requestOverlaySync();
        return new Component[] { Component.translatable(text().getLocation(), formattedAmount()) };
    }
}
