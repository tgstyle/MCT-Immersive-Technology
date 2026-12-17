package mctmods.immersivetechnology.common.gui;

import mctmods.immersivetechnology.common.blocks.connectors.logic.TimerBlockEntity;

import com.immersiveconvergence.api.gui.BaseContainerMenu;
import java.util.Objects;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TimerMenu extends BaseContainerMenu {
    public TimerBlockEntity tile;

    public TimerMenu(MenuType<TimerMenu> type, int id, Inventory _inv, TimerBlockEntity tile) {
        super(blockCtx(type, id, tile));
        Objects.requireNonNull(_inv);
        this.tile = tile;
    }

    public TimerMenu(MenuType<TimerMenu> type, int id, Inventory inv, FriendlyByteBuf buffer) {
        super(clientCtx(type, id));
        BlockPos pos = buffer.readBlockPos();
        Level level = inv.player.level();
        this.tile = (TimerBlockEntity) level.getBlockEntity(pos);
    }

    public static TimerMenu makeServer(MenuType<TimerMenu> type, int id, Inventory inv, TimerBlockEntity tile) { return new TimerMenu(type, id, inv, tile); }

    public static TimerMenu makeClient(MenuType<TimerMenu> type, int id, Inventory inv, FriendlyByteBuf buffer) { return new TimerMenu(type, id, inv, buffer); }

    public int getTarget() { return tile != null ? tile.getTarget() : 40; }

    @Override public boolean stillValid(@Nonnull Player player) { return tile == null || tile.stillValid(player); }

    @Override @Nonnull public ItemStack quickMoveStack(@Nonnull Player player, int index) { return ItemStack.EMPTY; }
}
