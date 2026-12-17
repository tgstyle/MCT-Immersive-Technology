package mctmods.immersivetechnology.common.blocks.metal.logic;

import static mctmods.immersivetechnology.common.blocks.metal.FluidValveBlock.OPEN;
import mctmods.immersivetechnology.core.util.TranslationKey;

import com.immersiveconvergence.api.block.BlockInterfaces;
import com.immersiveconvergence.api.block.FacingLimitation;
import com.immersiveconvergence.api.block.IClientTickableBE;
import com.immersiveconvergence.api.block.IOSDSyncSource;
import com.immersiveconvergence.api.block.IServerTickableBE;
import com.immersiveconvergence.api.gui.Reach;
import com.immersiveconvergence.api.network.MessageOSDRequest;
import com.immersiveconvergence.api.wires.ICConnectionPoint;
import com.immersiveconvergence.api.wires.ICWireType;
import com.immersiveconvergence.api.wires.fittings.ICConnectableBlockEntity;
import java.text.DecimalFormat;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public abstract class CommonValveBlockEntity extends ICConnectableBlockEntity implements IServerTickableBE, IClientTickableBE, MenuProvider, BlockInterfaces.IDirectionalBE, BlockInterfaces.IBlockOverlayText, BlockInterfaces.IHammerInteraction, IOSDSyncSource {
    final TranslationKey overlayNormal;
    final TranslationKey overlaySneakingFirstLine;
    final TranslationKey overlaySneakingSecondLine;
    final int GuiID;
    private static final DecimalFormat NUMBER_FORMAT = new DecimalFormat("#,##0.###");

    public CommonValveBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, TranslationKey overlayNormal, TranslationKey overlaySneakingFirstLine, TranslationKey overlaySneakingSecondLine, int GuiID) { super(type, pos, state); this.overlayNormal = overlayNormal; this.overlaySneakingFirstLine = overlaySneakingFirstLine; this.overlaySneakingSecondLine = overlaySneakingSecondLine; this.GuiID = GuiID; this.redstoneMode = 1; }

    public Direction facing = Direction.NORTH;
    public int packetLimit = 0;
    public int timeLimit = 0;
    public int keepSize = 0;
    public byte redstoneMode;
    public long acceptedAmount;
    public long lastAcceptedAmount;
    public int secondCounter;
    public int minuteCounter;
    public long average;
    public long lastAverage;
    public int packets;
    public int packetAverage;
    public int lastPacketAverage;
    public long[] averages = new long[60];
    public long[] packetTotals = new long[60];
    private int requestCooldown = 0;

    public void efficientSetChanged() { setChanged(); }

    public void calculateAverages() {
        long sum = 0;
        for (long avg : averages) { sum += avg; }
        average = sum / 60;
        sum = 0;
        for (long avg : packetTotals) { sum += avg; }
        packetAverage = (int)(sum / 60);
    }

    protected void updateBase() {
        if (level == null || level.isClientSide) { return; }
        if (++secondCounter < 20) { return; }
        efficientSetChanged();
        if (average == 0 && acceptedAmount > 0) for (int i = 0; i < 60; i++) { averages[i] = acceptedAmount; }
        if (packetAverage == 0 && packets > 0) for (int i = 0; i < 60; i++) { packetTotals[i] = packets; }
        if (averages[minuteCounter] != acceptedAmount || packetTotals[minuteCounter] != packets) {
            averages[minuteCounter] = acceptedAmount;
            packetTotals[minuteCounter] = packets;
            calculateAverages();
        }
        lastAcceptedAmount = acceptedAmount;
        acceptedAmount = 0;
        packets = 0;
        secondCounter = 0;
        if (++minuteCounter == 60) {
            lastPacketAverage = packetAverage;
            lastAverage = average;
            minuteCounter = 0;
        }
        markContainingBlockForUpdate(null);
    }

    @Override public CompoundTag osdSyncTag() {
        CompoundTag tag = new CompoundTag();
        tag.putLong("lastAcceptedAmount", lastAcceptedAmount);
        tag.putLong("average", average);
        tag.putInt("packetAverage", packetAverage);
        return tag;
    }

    @Override public void receiveOSDSync(CompoundTag tag) {
        lastAcceptedAmount = tag.getLong("lastAcceptedAmount");
        average = tag.getLong("average");
        packetAverage = tag.getInt("packetAverage");
    }

    @Override public void tickServer() { updateBase(); }

    @Override public void tickClient() { if (requestCooldown > 0) { requestCooldown--; } }

    @Override public void onLoad() {
        super.onLoad();
        facing = getBlockState().getValue(BlockStateProperties.FACING);
    }

    @Override public Component[] getOverlayText(@Nonnull Player player, @Nonnull HitResult mop, boolean hammer) {
        if (level == null) { return new Component[0]; }
        if (level.isClientSide && requestCooldown == 0) {
            MessageOSDRequest.send(worldPosition);
            requestCooldown = 20;
        }
        boolean open = getBlockState().getValue(OPEN);
        if (player.isCrouching()) {
            double avg = open ? average / 20.0 : 0;
            int pa = open ? packetAverage : 0;
            String avgStr = NUMBER_FORMAT.format(avg);
            String paStr = NUMBER_FORMAT.format(pa);
            return new Component[] { Component.translatable(overlaySneakingFirstLine.getLocation(), avgStr), Component.translatable(overlaySneakingSecondLine.getLocation(), paStr) };
        }
        else {
            long la = open ? lastAcceptedAmount : 0;
            String laStr = NUMBER_FORMAT.format(la);
            return new Component[] { Component.translatable(overlayNormal.getLocation(), laStr) };
        }
    }

    @Override public void readCustomNBT(CompoundTag nbt, boolean descPacket) {
        packetLimit = nbt.getInt("packetLimit");
        timeLimit = nbt.getInt("timeLimit");
        keepSize = nbt.getInt("keepSize");
        redstoneMode = nbt.getByte("redstoneMode");
        lastAcceptedAmount = nbt.getLong("lastAcceptedAmount");
        average = nbt.getLong("average");
        packetAverage = nbt.getInt("packetAverage");
        if (!descPacket) {
            acceptedAmount = nbt.getLong("acceptedAmount");
            secondCounter = nbt.getInt("secondCounter");
            minuteCounter = nbt.getInt("minuteCounter") % 60;
            if (nbt.contains("averages", 12)) {
                averages = nbt.getLongArray("averages");
                if (averages.length != 60) { averages = new long[60]; }
            }
            else if (nbt.contains("averages", 4)) {
                long avg = nbt.getLong("averages");
                for (int i = 0; i < 60; i++) { averages[i] = avg; }
            }
            else averages = new long[60];
            if (nbt.contains("packetTotals", 12)) {
                packetTotals = nbt.getLongArray("packetTotals");
                if (packetTotals.length != 60) { packetTotals = new long[60]; }
            }
            else packetTotals = new long[60];
            calculateAverages();
        }
    }

    @Override public void writeCustomNBT(CompoundTag nbt, boolean descPacket) {
        nbt.putInt("packetLimit", packetLimit);
        nbt.putInt("timeLimit", timeLimit);
        nbt.putInt("keepSize", keepSize);
        nbt.putByte("redstoneMode", redstoneMode);
        nbt.putLong("lastAcceptedAmount", lastAcceptedAmount);
        nbt.putLong("average", average);
        nbt.putInt("packetAverage", packetAverage);
        if (!descPacket) {
            nbt.putLong("acceptedAmount", acceptedAmount);
            nbt.putInt("secondCounter", secondCounter);
            nbt.putInt("minuteCounter", minuteCounter);
            nbt.putLongArray("averages", averages);
            nbt.putLongArray("packetTotals", packetTotals);
        }
    }

    @Override @Nonnull public Direction getFacing() { return this.facing; }

    @Override @Nonnull public Vec3 offset(@Nonnull ICConnectionPoint point, @Nonnull ICWireType cable) {
        double radius = cable.getRenderRadius();
        return new Vec3(.5 + (.5 - radius) * facing.getStepX(), .5 + (.5 - radius) * facing.getStepY(), .5 + (.5 - radius) * facing.getStepZ());
    }

    @Override public void setFacing(@Nonnull Direction facing) {
        this.facing = facing;
        invalidateCaps();
        if (level != null && !level.isClientSide) {
            BlockState state = getBlockState();
            if (state.hasProperty(BlockStateProperties.FACING)) { level.setBlock(worldPosition, state.setValue(BlockStateProperties.FACING, facing), 3); }
            markContainingBlockForUpdate(null);
            for (Direction d : Direction.values()) { level.neighborChanged(worldPosition.relative(d), getBlockState().getBlock(), worldPosition); }
        }
        efficientSetChanged();
    }

    @Override @Nonnull public FacingLimitation getFacingLimitation() { return FacingLimitation.SIDE_CLICKED; }

    @Override public boolean mirrorFacingOnPlacement() { return false; }

    @Override public boolean canHammerRotate() { return false; }

    @Override public boolean hammerUseSide(@Nonnull Direction side, @Nonnull Player player, @Nonnull InteractionHand hand, @Nonnull Vec3 hit) {
        if (level == null || level.isClientSide) { return false; }
        if (player.isShiftKeyDown()) {
            cycleRedstoneMode(player);
            return true;
        }
        Direction newFacing = side == Direction.DOWN ? facing.getCounterClockWise(side.getAxis()) : facing.getClockWise(side.getAxis());
        if (!canHammerFace(newFacing)) { return false; }
        setFacing(newFacing);
        return true;
    }

    protected boolean canHammerFace(Direction newFacing) { return true; }

    public void cycleRedstoneMode(Player player) {
        redstoneMode = (byte) (redstoneMode >= 2 ? 0 : redstoneMode + 1);
        TranslationKey message = switch (redstoneMode) {
            case 1 -> TranslationKey.OVERLAY_REDSTONE_NORMAL;
            case 2 -> TranslationKey.OVERLAY_REDSTONE_INVERTED;
            default -> TranslationKey.OVERLAY_REDSTONE_OFF;
        };
        player.displayClientMessage(Component.translatable(message.getLocation()), true);
        efficientSetChanged();
        updateRedstoneState();
    }

    public int getRSPower() {
        if (level == null) { return 0; }
        return level.getBestNeighborSignal(worldPosition);
    }

    protected int scaleByRedstone(int amount) { return redstoneMode > 0 ? (int) (amount * ((redstoneMode == 1 ? 15 - getRSPower() : getRSPower()) / 15.0)) : amount; }

    public boolean isOpenForRedstone() {
        if (redstoneMode == 0) { return true; }
        int power = getRSPower();
        return redstoneMode == 1 ? power == 0 : power > 0;
    }

    public void updateRedstoneState() {
        boolean shouldOpen = isOpenForRedstone();
        BlockState state = getBlockState();
        if (state.getValue(OPEN) != shouldOpen) {
            if (level != null) { level.setBlock(worldPosition, state.setValue(OPEN, shouldOpen), 3); }
            markContainingBlockForUpdate(null);
        }
    }

    @Override public void receiveMessageFromClient(CompoundTag nbt) {
        packetLimit = nbt.getInt("packetLimit");
        timeLimit = nbt.getInt("timeLimit");
        keepSize = nbt.getInt("keepSize");
        efficientSetChanged();
        markContainingBlockForUpdate(null);
    }

    public static int longToInt(long value) { return value > Integer.MAX_VALUE ? Integer.MAX_VALUE : value < Integer.MIN_VALUE ? Integer.MIN_VALUE : (int) value; }

    public int timeAllowance() {
        if (timeLimit <= 0) { return Integer.MAX_VALUE; }
        long allowed = (long)timeLimit * (Math.min(secondCounter, 19) + 1) / 20 - acceptedAmount;
        return (int)Math.max(0L, Math.min(allowed, Integer.MAX_VALUE));
    }

    public abstract AbstractContainerMenu createMenu(int id, @Nonnull Inventory playerInventory, @Nonnull Player player);

    @Nonnull public abstract Component getDisplayName();

    public boolean stillValid(Player player) { return Reach.within(this, player); }
}
