package mctmods.immersivetechnology.common.multiblocks.metal.logic;

import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.core.lib.Reference;
import mctmods.immersivetechnology.common.multiblocks.metal.recipe.BoilerLiquidRecipe;
import mctmods.immersivetechnology.core.config.CommonConfig;
import mctmods.immersivetechnology.core.config.ServerConfig;
import mctmods.immersivetechnology.core.registration.Sounds;
import mctmods.immersivetechnology.core.util.SyncFlag;
import mctmods.immersivetechnology.core.util.FluidContainers;
import mctmods.immersivetechnology.core.util.HeatUtils;
import mctmods.immersivetechnology.core.util.IDisplaySyncState;
import mctmods.immersivetechnology.core.util.Ignition;

import com.immersiveconvergence.ImmersiveConvergence;
import com.immersiveconvergence.api.capability.HeatCapabilities;
import com.immersiveconvergence.api.multiblock.ShapeData;
import com.immersiveconvergence.api.capability.IHeatConsumer;
import com.immersiveconvergence.api.capability.IHeatProvider;
import com.immersiveconvergence.api.client.MachineSound;
import com.immersiveconvergence.api.integration.DisplayLines;
import com.immersiveconvergence.api.multiblock.IDataReloadAware;
import com.immersiveconvergence.api.multiblock.MultiblockPOIHelper;
import com.immersiveconvergence.api.multiblock.PoIJSONSchema;
import com.immersiveconvergence.api.multiblock.blocks.component.IClientTickableComponent;
import com.immersiveconvergence.api.multiblock.blocks.component.IMultiblockComponent;
import com.immersiveconvergence.api.multiblock.blocks.component.IServerTickableComponent;
import com.immersiveconvergence.api.multiblock.blocks.component.RedstoneControl;
import com.immersiveconvergence.api.multiblock.blocks.env.IInitialMultiblockContext;
import com.immersiveconvergence.api.multiblock.blocks.env.IMultiblockContext;
import com.immersiveconvergence.api.multiblock.blocks.logic.IMultiblockLogic;
import com.immersiveconvergence.api.multiblock.blocks.util.RelativeBlockFace;
import com.immersiveconvergence.api.multiblock.blocks.util.ShapeType;
import com.immersiveconvergence.api.util.ConstrainedItemHandler;
import com.immersiveconvergence.api.util.MarkableFluidTank;
import com.immersiveconvergence.api.util.MultiBlockInventoryUtils;
import com.immersiveconvergence.api.util.MultiTankFluidHandler;
import com.immersiveconvergence.api.util.RecipeCache;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.IFluidTank;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

public class BoilerLiquidLogic implements IMultiblockLogic<BoilerLiquidLogic.State>, IServerTickableComponent<BoilerLiquidLogic.State>, IClientTickableComponent<BoilerLiquidLogic.State> {
    public static final int INPUT_FUEL_SLOT_FILLED = 0;
    public static final int INPUT_FUEL_SLOT_EMPTY = 1;
    public static BlockPos REDSTONE_POI;
    public static List<BlockPos> COMPARATOR_POSITIONS;
    public static List<BlockPos> IGNITION_POIS;
    public static List<BlockPos> INPUT_FLUID_POIS;
    public static List<BlockPos> HEAT_OUTPUT_POIS;
    public static BlockPos SOUND_POI;
    public static List<BlockPos> EXHAUST_POIS;
    private static RelativeBlockFace INPUT_FLUID_FACING;
    public static RelativeBlockFace HEAT_OUTPUT_FACING;
    public static RelativeBlockFace IGNITION_FACING;

    static { ShapeData.readPois(Reference.class, Reference.MODID,"boiler_liquid", BoilerLiquidLogic::loadPois); }

    public static double defaultWorkingHeatLevel() { return CommonConfig.boilerDefaultWorkingHeat(); }

    public static double pilotHeat() { return ServerConfig.boilerLiquidPilotHeat; }

    @Override public void tickClient(IMultiblockContext<State> ctx) {
        State state = ctx.getState();
        if (ImmersiveTechnology.proxy.getClientPlayer() == null) { return; }
        Vec3 soundPos = Vec3.atCenterOf(ctx.getLevel().toAbsolute(SOUND_POI));
        float vol = ImmersiveConvergence.proxy.attenuated(soundPos, 8, 2 * (float) (state.heatLevel / state.workingHeatLevel));
        if ((!state.pilotLit || state.heatLevel > pilotHeat()) && state.heatLevel > 0 && vol > 0.01f && !state.isSoundPlaying.getAsBoolean()) { state.isSoundPlaying = MachineSound.startSound(() -> (!state.pilotLit || state.heatLevel > pilotHeat()) && state.heatLevel > 0, ctx.isValid(), soundPos, Sounds.boiler_liquid, () -> ImmersiveConvergence.proxy.attenuated(soundPos, 8, 2 * (float) (state.heatLevel / state.workingHeatLevel)), () -> (float) (state.heatLevel / state.workingHeatLevel)); }
        if (state.pilotLit && state.heatLevel <= pilotHeat() && state.heatLevel > 0 && vol > 0.01f && !state.isPilotSoundPlaying.getAsBoolean()) { state.isPilotSoundPlaying = MachineSound.startSound(() -> state.pilotLit && state.heatLevel <= pilotHeat() && state.heatLevel > 0, ctx.isValid(), soundPos, Sounds.pilot, () -> ImmersiveConvergence.proxy.attenuated(soundPos, 8, 2 * (float) (pilotHeat() / state.workingHeatLevel)), () -> (float) (pilotHeat() / state.workingHeatLevel)); }
        if (state.pilotLit) { ImmersiveConvergence.proxy.boilerExhaust(ctx.getLevel().getRawLevel(), ctx.getLevel().toAbsolute(EXHAUST_POIS.getFirst()), state.heatLevel > pilotHeat() && state.rsState.isEnabled(ctx) && HeatUtils.hasWater(state.boilerInput)); }
    }

    @Override public void tickServer(IMultiblockContext<State> ctx) {
        State state = ctx.getState();
        Level level = ctx.getLevel().getRawLevel();
        boolean prevTanksDirty = state.tanksDirty;
        boolean prevInventoryDirty = state.inventoryDirty;
        double prevHeatLevel = state.heatLevel;
        boolean prevPilotLit = state.pilotLit;
        boolean wasActive = state.active;
        MarkableFluidTank fuel = state.tanks.input1();
        if (fuel.getFluidAmount() <= 0) { state.pilotLit = false; }
        double delta = ServerConfig.boilerLiquidHeatLossPerTick;
        boolean fullMode = state.rsState.isEnabled(ctx) && HeatUtils.hasWater(state.boilerInput);
        if (state.pilotLit) {
            state.lastFuel = fuel.getFluidAmount() > 0 ? state.recipeGetter.apply(level, fuel.getFluid().copyWithAmount(Integer.MAX_VALUE)) : null;
            if (state.lastFuel != null) {
                state.targetHeat = state.lastFuel.getTargetHeat();
                state.workingHeatLevel = state.targetHeat;
                int drainAmount = state.lastFuel.getInputAmount();
                if (fullMode && fuel.drain(drainAmount, FluidAction.EXECUTE).getAmount() == drainAmount) {
                    if (state.heatLevel < state.targetHeat) { state.heatLevel = Math.min(state.heatLevel + state.lastFuel.getHeatPerTick(), state.targetHeat); }
                    else { state.heatLevel = Math.max(state.heatLevel - delta, state.targetHeat); }
                }
                else if (fuel.drain(1, FluidAction.EXECUTE).getAmount() >= 1) { state.heatLevel = Math.max(state.heatLevel - delta, pilotHeat()); }
                else { state.heatLevel = Math.max(state.heatLevel - delta, 0); }
            }
            else {
                state.pilotLit = false;
                state.heatLevel = Math.max(state.heatLevel - delta, 0);
                state.workingHeatLevel = defaultWorkingHeatLevel();
            }
        }
        else { state.heatLevel = Math.max(state.heatLevel - delta, 0); }
        FluidContainers.emptyBucket(fuel, state.inventory, INPUT_FUEL_SLOT_FILLED, INPUT_FUEL_SLOT_EMPTY);
        state.active = state.pilotLit && fullMode && state.heatLevel >= state.workingHeatLevel;
        int newComparatorValue = state.workingHeatLevel > 0 ? (int) Math.min(15, (15 * state.heatLevel) / state.workingHeatLevel) : 0;
        boolean comparatorChanged = ctx.updateComparatorOutputs(state.lastComparatorValue, newComparatorValue, COMPARATOR_POSITIONS);
        state.lastComparatorValue = newComparatorValue;
        state.syncFlag.flush(ctx, prevHeatLevel != state.heatLevel || prevPilotLit != state.pilotLit || wasActive != state.active || prevTanksDirty != state.tanksDirty || prevInventoryDirty != state.inventoryDirty || comparatorChanged);
    }

    @Override public void registerCapabilities(IMultiblockComponent.CapabilityRegistrar<State> register) {
        register.register(Capabilities.FluidHandler.BLOCK, (state, position) -> {
            RelativeBlockFace side = position.side();
            return INPUT_FLUID_POIS.contains(position.posInMultiblock()) && (side == null || side == INPUT_FLUID_FACING) ? state.fluidInputHandler : null;
        });
        register.register(HeatCapabilities.HEAT_PROVIDER, (state, position) -> {
            RelativeBlockFace side = position.side();
            return HEAT_OUTPUT_POIS.contains(position.posInMultiblock()) && (side == null || side == HEAT_OUTPUT_FACING) ? state.heatProvider : null;
        });
    }

    @Override public void dropExtraItems(State state, Consumer<ItemStack> drop) { MultiBlockInventoryUtils.dropItems(state.inventory, drop); }

    @Override public State createInitialState(IInitialMultiblockContext<State> ctx) { return new State(ctx); }

    @Override public Function<BlockPos, VoxelShape> shapeGetter(ShapeType shapeType) { return ShapeData.get(Reference.class, Reference.MODID,"boiler_liquid").getter; }

    public static class State implements IDisplaySyncState, IDataReloadAware {
        public final BiFunction<Level, FluidStack, BoilerLiquidRecipe> recipeGetter = RecipeCache.cached(BoilerLiquidRecipe::findRecipe);
        public final RedstoneControl.RSState rsState = RedstoneControl.RSState.enabledByDefault();
        public final BoilerTank tanks;
        public final IFluidHandler fluidInputHandler;
        public final IHeatProvider heatProvider = () -> this.heatLevel;
        public Supplier<IHeatConsumer> boilerInput;
        public final ConstrainedItemHandler inventory;
        public double heatLevel = 0;
        public int lastComparatorValue = -1;
        public BoilerLiquidRecipe lastFuel;
        public double targetHeat = defaultWorkingHeatLevel();
        public double workingHeatLevel = defaultWorkingHeatLevel();
        public boolean pilotLit = false;
        public boolean active = false;
        public BooleanSupplier isSoundPlaying = () -> false;
        public BooleanSupplier isPilotSoundPlaying = () -> false;
        public boolean tanksDirty = false;
        public boolean inventoryDirty = false;
        private final SyncFlag syncFlag = new SyncFlag();

        public State(IInitialMultiblockContext<State> ctx) {
            Runnable onChanged = () -> { syncFlag.mark(); this.tanksDirty = true; this.inventoryDirty = true; };
            tanks = new BoilerTank(onChanged);
            inventory = new ConstrainedItemHandler(List.of(ConstrainedItemHandler.IOConstraint.FLUID_INPUT, ConstrainedItemHandler.IOConstraint.OUTPUT), onChanged);
            fluidInputHandler = new MultiTankFluidHandler(tanks.input1(), false, true, null);
            bindOutputs(ctx);
        }

        @Override public void onDataReload(IInitialMultiblockContext<?> context) {
            lastComparatorValue = -1;
            bindOutputs(context);
        }

        private void bindOutputs(IInitialMultiblockContext<?> context) { boilerInput = context.getCapabilityAt(HeatCapabilities.HEAT_CONSUMER, MultiblockPOIHelper.opposing(HEAT_OUTPUT_FACING, HEAT_OUTPUT_POIS.getFirst())); }

        public double getWorkingHeatLevel() { return workingHeatLevel; }

        @Override public void writeSaveNBT(CompoundTag nbt, HolderLookup.Provider provider) {
            rsState.writeSaveNBT(nbt, provider);
            nbt.put("tanks", tanks.toNBT(provider));
            nbt.putDouble("heatLevel", heatLevel);
            nbt.putBoolean("pilotLit", pilotLit);
            nbt.putDouble("targetHeat", targetHeat);
            nbt.put("inventory", inventory.serializeNBT(provider));
        }

        @Override public void readSaveNBT(CompoundTag nbt, HolderLookup.Provider provider) {
            rsState.readSaveNBT(nbt, provider);
            tanks.readNBT(nbt.getCompound("tanks"), provider);
            heatLevel = nbt.getDouble("heatLevel");
            pilotLit = nbt.getBoolean("pilotLit");
            targetHeat = nbt.getDouble("targetHeat");
            inventory.deserializeNBT(provider, nbt.getCompound("inventory"));
            tanksDirty = false;
            inventoryDirty = false;
        }

        @Override public boolean isActive() { return active; }

        @Override public IItemHandlerModifiable getInventory() { return inventory; }

        @Override public IFluidTank[] getInternalTanks() { return new IFluidTank[]{tanks.input1()}; }

        @Override public void writeDisplaySyncNBT(CompoundTag nbt, HolderLookup.Provider provider) {
            nbt.putBoolean("active", active);
            nbt.putDouble("heatLevel", heatLevel);
            nbt.putBoolean("pilotLit", pilotLit);
            nbt.put("tanks", tanks.toNBT(provider));
            nbt.put("inventory", inventory.serializeNBT(provider));
            nbt.putDouble("workingHeatLevel", workingHeatLevel);
        }

        @Override public void readDisplaySyncNBT(CompoundTag nbt, HolderLookup.Provider provider) {
            active = nbt.getBoolean("active");
            heatLevel = nbt.getDouble("heatLevel");
            pilotLit = nbt.getBoolean("pilotLit");
            tanks.readNBT(nbt.getCompound("tanks"), provider);
            inventory.deserializeNBT(provider, nbt.getCompound("inventory"));
            workingHeatLevel = nbt.getDouble("workingHeatLevel");
            tanksDirty = false;
            inventoryDirty = false;
        }

        @Override public void addDisplayLines(Level level, DisplayLines lines) {
            lines.temperature(heatLevel, workingHeatLevel);
            if (tanks.input1().getFluid().isEmpty()) { lines.fuelEmpty(); }
        }
    }

    public record BoilerTank(MarkableFluidTank input1) {
        public BoilerTank(Runnable markDirty) { this(new MarkableFluidTank(ServerConfig.boilerLiquidTankCapacity, v -> markDirty.run())); }

        public static BoilerTank makeClient() { return new BoilerTank(() -> {}); }

        public CompoundTag toNBT(HolderLookup.Provider provider) {
            CompoundTag tag = new CompoundTag();
            tag.put("input1", input1.writeToNBT(provider, new CompoundTag()));
            return tag;
        }

        public void readNBT(CompoundTag tag, HolderLookup.Provider provider) { input1.readFromNBT(provider, tag.getCompound("input1")); }
    }

    private static void loadPois(List<PoIJSONSchema> pois) {
        REDSTONE_POI = MultiblockPOIHelper.getPosList(pois, "redstone0").getFirst();
        COMPARATOR_POSITIONS = MultiblockPOIHelper.getPosList(pois, "comparator0");
        IGNITION_POIS = MultiblockPOIHelper.getPosList(pois, "ignition0");
        INPUT_FLUID_POIS = MultiblockPOIHelper.getPosList(pois, "fluid_input0");
        HEAT_OUTPUT_POIS = MultiblockPOIHelper.getPosList(pois, "heat_output0");
        SOUND_POI = MultiblockPOIHelper.getPosList(pois, "sound0").getFirst();
        EXHAUST_POIS = MultiblockPOIHelper.getPosList(pois, "exhaust0");
        INPUT_FLUID_FACING = MultiblockPOIHelper.getFacing(pois, "fluid_input0");
        HEAT_OUTPUT_FACING = MultiblockPOIHelper.getFacing(pois, "heat_output0");
        IGNITION_FACING = MultiblockPOIHelper.getFacing(pois, "ignition0");
    }

    public static class BoilerLiquidProcess implements IMultiblockComponent<BoilerLiquidLogic.State> {
        @Override public ItemInteractionResult click(IMultiblockContext<BoilerLiquidLogic.State> ctx, BlockPos posInMultiblock, Player player, InteractionHand hand, BlockHitResult absoluteHit, boolean isClient) {
            if (Ignition.misses(ctx, posInMultiblock, absoluteHit, player.getItemInHand(hand), BoilerLiquidLogic.IGNITION_POIS, BoilerLiquidLogic.IGNITION_FACING)) { return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION; }
            BoilerLiquidLogic.State state = ctx.getState();
            if (state.pilotLit || state.tanks.input1().getFluidAmount() <= 0 || BoilerLiquidRecipe.findRecipe(ctx.getLevel().getRawLevel(), state.tanks.input1().getFluid()) == null) { return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION; }
            if (isClient) { return ItemInteractionResult.SUCCESS; }
            state.pilotLit = true;
            state.heatLevel = BoilerLiquidLogic.pilotHeat();
            Ignition.light(ctx, BoilerLiquidLogic.IGNITION_POIS.getFirst(), player, hand);
            return ItemInteractionResult.SUCCESS;
        }
    }
}
