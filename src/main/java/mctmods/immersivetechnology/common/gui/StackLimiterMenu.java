package mctmods.immersivetechnology.common.gui;

import mctmods.immersivetechnology.common.blocks.metal.logic.StackLimiterBlockEntity;

import com.immersiveconvergence.api.gui.BaseContainerMenu;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

@SuppressWarnings("unused") public class StackLimiterMenu extends BaseContainerMenu {
    public StackLimiterBlockEntity tile;
    private int packetLimit;
    private int timeLimit;
    private int keepSize;

    public StackLimiterMenu(MenuType<StackLimiterMenu> type, int id, Inventory inv, StackLimiterBlockEntity tile) {
        super(BaseContainerMenu.blockCtx(type, id, tile));
        this.tile = tile;
        addDataSlot(new DataSlot() { public int get() { return tile.packetLimit; } public void set(int v) { packetLimit = v; } });
        addDataSlot(new DataSlot() { public int get() { return tile.timeLimit; } public void set(int v) { timeLimit = v; } });
        addDataSlot(new DataSlot() { public int get() { return tile.keepSize; } public void set(int v) { keepSize = v; } });
    }

    public StackLimiterMenu(MenuType<StackLimiterMenu> type, int id, Inventory inv, FriendlyByteBuf buffer) {
        super(BaseContainerMenu.clientCtx(type, id));
        BlockPos pos = buffer.readBlockPos();
        this.tile = (StackLimiterBlockEntity) inv.player.level().getBlockEntity(pos);
        addDataSlot(new DataSlot() { public int get() { return 0; } public void set(int v) { packetLimit = v; } });
        addDataSlot(new DataSlot() { public int get() { return 0; } public void set(int v) { timeLimit = v; } });
        addDataSlot(new DataSlot() { public int get() { return 0; } public void set(int v) { keepSize = v; } });
    }

    public static StackLimiterMenu makeServer(MenuType<StackLimiterMenu> type, int id, Inventory inv, StackLimiterBlockEntity tile) { return new StackLimiterMenu(type, id, inv, tile); }

    public static StackLimiterMenu makeClient(MenuType<StackLimiterMenu> type, int id, Inventory inv, FriendlyByteBuf buffer) { return new StackLimiterMenu(type, id, inv, buffer); }

    @Override public boolean stillValid(@Nonnull Player player) { return tile == null || tile.stillValid(player); }

    @Override @Nonnull public ItemStack quickMoveStack(@Nonnull Player pPlayer, int pIndex) { return ItemStack.EMPTY; }

    public int getPacketLimit() { return packetLimit; }

    public int getTimeLimit() { return timeLimit; }

    public int getKeepSize() { return keepSize; }
}
