package mctmods.immersivetechnology.common.multiblocks.metal.logic;

import mctmods.immersivetechnology.common.recipes.HeatExchangerRecipe;
import mctmods.immersivetechnology.core.config.ServerConfig;
import mctmods.immersivetechnology.core.registration.Sounds;
import mctmods.immersivetechnology.core.util.Reference;

import com.google.common.collect.ImmutableList;
import com.immersiveconvergence.ImmersiveConvergence;
import com.immersiveconvergence.api.client.MachineSound;
import com.immersiveconvergence.api.crafting.ICRecipeMiss;
import com.immersiveconvergence.api.energy.ICEnergyStorageAveraging;
import com.immersiveconvergence.api.energy.SyncEnergyStorage;
import com.immersiveconvergence.api.integration.DisplayLines;
import com.immersiveconvergence.api.multiblock.IDataReloadAware;
import com.immersiveconvergence.api.multiblock.IFluidOutputPump;
import com.immersiveconvergence.api.multiblock.IProcessContext;
import com.immersiveconvergence.api.multiblock.MultiblockPOIHelper;
import com.immersiveconvergence.api.multiblock.PoIJSONSchema;
import com.immersiveconvergence.api.multiblock.ShapeData;
import com.immersiveconvergence.api.multiblock.blocks.component.IClientTickableComponent;
import com.immersiveconvergence.api.multiblock.blocks.component.IServerTickableComponent;
import com.immersiveconvergence.api.multiblock.blocks.component.RedstoneControl;
import com.immersiveconvergence.api.multiblock.blocks.env.IInitialMultiblockContext;
import com.immersiveconvergence.api.multiblock.blocks.env.IMultiblockContext;
import com.immersiveconvergence.api.multiblock.blocks.env.IMultiblockLevel;
import com.immersiveconvergence.api.multiblock.blocks.logic.IMultiblockLogic;
import com.immersiveconvergence.api.multiblock.blocks.util.*;
import com.immersiveconvergence.api.multiblock.process.MultiblockProcessInMachine;
import com.immersiveconvergence.api.multiblock.process.MultiblockProcessor;
import com.immersiveconvergence.api.multiblock.process.ProcessContext;
import com.immersiveconvergence.api.multiblock.process.ProcessUtils;
import com.immersiveconvergence.api.multiblock.util.IDisplaySyncState;
import com.immersiveconvergence.api.multiblock.util.SyncFlag;
import com.immersiveconvergence.api.util.MarkableFluidTank;
import com.immersiveconvergence.api.util.MultiTankFluidHandler;
import com.immersiveconvergence.api.util.RecipeCache;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.wrapper.EmptyHandler;

public class HeatExchangerLogic implements IMultiblockLogic<HeatExchangerLogic.State>, IServerTickableComponent<HeatExchangerLogic.State>, IClientTickableComponent<HeatExchangerLogic.State>, IFluidOutputPump<HeatExchangerLogic.State> {
    public static BlockPos REDSTONE_POI;
    public static List<BlockPos> COMPARATOR_POSITIONS;
    public static List<BlockPos> INPUT_FLUID_0_POIS;
    public static List<BlockPos> INPUT_FLUID_1_POIS;
    public static List<BlockPos> OUTPUT_FLUID_0_POIS;
    public static List<BlockPos> OUTPUT_FLUID_1_POIS;
    public static List<BlockPos> ENERGY_INPUT_POIS;
    public static List<BlockPos> SOUND_POIS;
    public static List<BlockPos> INPUT_FLUID_POIS;
    private static RelativeBlockFace INPUT_FLUID_0_FACING;
    private static RelativeBlockFace INPUT_FLUID_1_FACING;
    private static RelativeBlockFace OUTPUT_FLUID_0_FACING;
    private static RelativeBlockFace OUTPUT_FLUID_1_FACING;
    private static RelativeBlockFace ENERGY_INPUT_FACING;

    static { ShapeData.readPois(Reference.class, Reference.MODID, "heat_exchanger", HeatExchangerLogic::loadPois); }

    private static int inputTankCapacity() { return ServerConfig.heatExchangerInputTankCapacity; }

    private static int outputTankCapacity() { return ServerConfig.heatExchangerOutputTankCapacity; }

    private static int energyCapacity() { return ServerConfig.heatExchangerEnergyCapacity; }

    private static int energyMaxIo() { return ServerConfig.heatExchangerEnergyMaxIO; }

    @Override public State createInitialState(IInitialMultiblockContext<State> ctx) { return new State(ctx); }

    @Override public void tickClient(IMultiblockContext<State> ctx) {
        final State state = ctx.getState();
        if (SOUND_POIS.isEmpty()) { return; }
        Vec3 soundPos = ctx.getLevel().toAbsolute(Vec3.atCenterOf(SOUND_POIS.get(0)));
        if (state.active && ImmersiveConvergence.proxy.attenuated(soundPos, 32, 1) > 0.01f && !state.isSoundPlaying.getAsBoolean()) { state.isSoundPlaying = MachineSound.startSound(() -> state.active, ctx.isValid(), soundPos, Sounds.heatExchanger, () -> ImmersiveConvergence.proxy.attenuated(soundPos, 32, 1), () -> 1f); }
    }

    @Override public void tickServer(IMultiblockContext<State> ctx) {
        final State state = ctx.getState();
        final Level level = ctx.getLevel().getRawLevel();
        state.energy.updateAverage();
        int prevEnergy = state.energy.getEnergyStored();
        CompoundTag prevTanksNBT = state.tanks.toNBT();
        boolean wasActive = state.active;
        state.active = state.processor.tickServer(state, ctx.getLevel(), state.rsState.isEnabled(ctx));
        HeatExchangerRecipe recipe = state.misses.find(level, state.tanks.input0.getFluid(), state.tanks.input1.getFluid(), (first, second) -> state.recipeGetter.apply(level, first, second));
        tryEnqueueProcess(state, level, recipe);
        boolean progressChanged = false;
        if (!state.processor.getQueue().isEmpty()) {
            HeatExchangerProcess current = (HeatExchangerProcess) state.processor.getQueue().get(0);
            int newProg = current.getCurrentTick();
            int newTotal = current.getMaxTicks(level);
            if (newProg != state.processProgress || newTotal != state.totalProcessTime) {
                state.processProgress = newProg;
                state.totalProcessTime = newTotal;
                progressChanged = true;
            }
        }
        else if (state.processProgress > 0 || state.totalProcessTime > 0) {
            state.processProgress = 0;
            state.totalProcessTime = 0;
            progressChanged = true;
        }
        pumpOutputs(ctx);
        int newQueueSize = state.processor.getQueueSize();
        boolean queueSizeChanged = newQueueSize != state.queueSize;
        if (queueSizeChanged) { state.queueSize = newQueueSize; }
        int maxEnergy = state.energy.getMaxEnergyStored();
        int newComparatorValue = maxEnergy > 0 ? (15 * state.energy.getEnergyStored()) / maxEnergy : 0;
        boolean comparatorChanged = ctx.updateComparatorOutputs(state.lastComparatorValue, newComparatorValue, COMPARATOR_POSITIONS);
        state.lastComparatorValue = newComparatorValue;
        state.syncFlag.flush(ctx, wasActive != state.active || prevEnergy != state.energy.getEnergyStored() || !prevTanksNBT.equals(state.tanks.toNBT()) || progressChanged || queueSizeChanged || comparatorChanged);
    }

    private static void tryEnqueueProcess(State state, Level level, HeatExchangerRecipe recipe) {
        if (state.processor.getQueueSize() >= state.processor.getMaxQueueSize() || recipe == null) { return; }
        int need1 = recipe.input1 != null ? recipe.input1.getAmount() : 0;
        if (state.tanks.input0.getFluidAmount() < recipe.input0.getAmount() || state.tanks.input1.getFluidAmount() < need1) { return; }
        int space0 = state.tanks.output0.getCapacity() - state.tanks.output0.getFluidAmount();
        int space1 = recipe.output1 != null ? state.tanks.output1.getCapacity() - state.tanks.output1.getFluidAmount() : state.tanks.output1.getCapacity();
        if (space0 < recipe.output0.getAmount() || space1 < (recipe.output1 != null ? recipe.output1.getAmount() : 0)) { return; }
        state.processor.addProcessToQueue(new HeatExchangerProcess(recipe), level, false);
    }

    @Override public List<BlockPos> getOutputPositions() { return ImmutableList.of(OUTPUT_FLUID_0_POIS.get(0), OUTPUT_FLUID_1_POIS.get(0)); }

    @Override public Direction getOutputDirection(IMultiblockContext<State> ctx) { return null; }

    @Override public List<RelativeBlockFace> getOutputFacings() { return ImmutableList.of(OUTPUT_FLUID_0_FACING, OUTPUT_FLUID_1_FACING); }

    @Override public List<MarkableFluidTank> getOutputTanks(State state) { return ImmutableList.of(state.tanks.output0, state.tanks.output1); }

    @Override public <T> LazyOptional<T> getCapability(IMultiblockContext<State> ctx, CapabilityPosition position, Capability<T> cap) {
        BlockPos localPos = position.posInMultiblock();
        RelativeBlockFace side = position.side();
        if (cap == ForgeCapabilities.FLUID_HANDLER) {
            if (INPUT_FLUID_0_POIS.contains(localPos) && (side == null || side == INPUT_FLUID_0_FACING)) { return ctx.getState().inputCap[0].cast(ctx); }
            if (INPUT_FLUID_1_POIS.contains(localPos) && (side == null || side == INPUT_FLUID_1_FACING)) { return ctx.getState().inputCap[1].cast(ctx); }
            if (OUTPUT_FLUID_0_POIS.contains(localPos) && (side == null || side == OUTPUT_FLUID_0_FACING)) { return ctx.getState().outputCap[0].cast(ctx); }
            if (OUTPUT_FLUID_1_POIS.contains(localPos) && (side == null || side == OUTPUT_FLUID_1_FACING)) { return ctx.getState().outputCap[1].cast(ctx); }
        }
        else if (cap == ForgeCapabilities.ENERGY) {
            if (ENERGY_INPUT_POIS.contains(localPos) && (side == null || side == ENERGY_INPUT_FACING)) { return ctx.getState().energyCap.cast(ctx); }
        }
        return LazyOptional.empty();
    }

    @Override public void dropExtraItems(State state, Consumer<ItemStack> drop) {}

    @Override public Function<BlockPos, VoxelShape> shapeGetter(ShapeType shapeType) { return ShapeData.get(Reference.class, Reference.MODID, "heat_exchanger").getter; }

    public static class State implements IDisplaySyncState, IProcessContext.ProcessContextInMachine<HeatExchangerRecipe>, IDataReloadAware {
        private static final IItemHandlerModifiable EMPTY_INVENTORY = new EmptyHandler();
        public final RecipeCache.TriFunction<Level, FluidStack, FluidStack, HeatExchangerRecipe> recipeGetter = RecipeCache.cached3(HeatExchangerRecipe::findRecipe);
        public final ICRecipeMiss misses = new ICRecipeMiss();
        public final HeatExchangerTanks tanks;
        @SuppressWarnings("unchecked") public final StoredCapability<IFluidHandler>[] inputCap = new StoredCapability[2];
        @SuppressWarnings("unchecked") public final StoredCapability<IFluidHandler>[] outputCap = new StoredCapability[2];
        public final StoredCapability<IEnergyStorage> energyCap;
        public final ICEnergyStorageAveraging energy;
        public boolean active = false;
        public RedstoneControl.RSState rsState = RedstoneControl.RSState.enabledByDefault();
        public final MultiblockProcessor.InMachineProcessor<HeatExchangerRecipe> processor;
        public BooleanSupplier isSoundPlaying = () -> false;
        private final SyncFlag syncFlag = new SyncFlag();
        public int processProgress = 0;
        public int totalProcessTime = 0;
        public int queueSize = 0;
        public int lastComparatorValue = -1;

        public State(IInitialMultiblockContext<State> ctx) {
            final Runnable markDirty = ctx.getMarkDirtyRunnable();
            final Runnable onChanged = syncFlag::mark;
            tanks = new HeatExchangerTanks(onChanged);
            energy = new SyncEnergyStorage(energyCapacity(), energyMaxIo(), onChanged);
            inputCap[0] = new StoredCapability<>(new MultiTankFluidHandler(tanks.input0, false, true, null));
            inputCap[1] = new StoredCapability<>(new MultiTankFluidHandler(tanks.input1, false, true, null));
            outputCap[0] = new StoredCapability<>(new MultiTankFluidHandler(tanks.output0, true, false, null));
            outputCap[1] = new StoredCapability<>(new MultiTankFluidHandler(tanks.output1, true, false, null));
            energyCap = new StoredCapability<>(energy);
            processor = new MultiblockProcessor.InMachineProcessor<>(1, 0f, 1, markDirty, HeatExchangerRecipe.RECIPES::getById);
        }

        @Override public void onDataReload(IInitialMultiblockContext<?> context) { lastComparatorValue = -1; misses.clear(); }

        @Override public void writeSaveNBT(CompoundTag nbt) {
            nbt.put("tanks", tanks.toNBT());
            energy.save(nbt, "energy");
            nbt.put("processor", processor.toNBT());
            nbt.putInt("processProgress", processProgress);
            nbt.putInt("totalProcessTime", totalProcessTime);
            rsState.writeSaveNBT(nbt);
        }

        @Override public void readSaveNBT(CompoundTag nbt) {
            tanks.readNBT(nbt.getCompound("tanks"));
            energy.load(nbt, "energy");
            processor.fromNBT(nbt.getList("processor", Tag.TAG_COMPOUND), HeatExchangerProcess::new);
            processProgress = nbt.getInt("processProgress");
            totalProcessTime = nbt.getInt("totalProcessTime");
            rsState.readSaveNBT(nbt);
        }

        @Override public boolean isActive() { return active; }

        @Override public IFluidTank[] getInternalTanks() { return new IFluidTank[]{tanks.input0, tanks.input1, tanks.output0, tanks.output1}; }

        @Override public List<IEnergyStorage> getEnergies() { return List.of(); }

        @Override public void writeDisplaySyncNBT(CompoundTag nbt) {
            nbt.putBoolean("active", active);
            nbt.put("tanks", tanks.toNBT());
            energy.save(nbt, "energy");
            nbt.putInt("processProgress", processProgress);
            nbt.putInt("totalProcessTime", totalProcessTime);
            nbt.putInt("queueSize", queueSize);
        }

        @Override public void readDisplaySyncNBT(CompoundTag nbt) {
            active = nbt.getBoolean("active");
            tanks.readNBT(nbt.getCompound("tanks"));
            energy.load(nbt, "energy");
            processProgress = nbt.getInt("processProgress");
            totalProcessTime = nbt.getInt("totalProcessTime");
            queueSize = nbt.getInt("queueSize");
        }

        @Override public ICEnergyStorageAveraging getEnergyStorage() { return energy; }

        @Override public IItemHandlerModifiable getInventory() { return EMPTY_INVENTORY; }

        @Override public int[] getOutputSlots() { return new int[0]; }

        @Override public int[] getOutputTanks() { return new int[]{2, 3}; }

        @Override public void addDisplayLines(Level level, DisplayLines lines) {
            if (queueSize > 0) { lines.percent(totalProcessTime > 0 ? processProgress * 100 / totalProcessTime : 0); }
        }
    }

    public record HeatExchangerTanks(MarkableFluidTank input0, MarkableFluidTank input1, MarkableFluidTank output0, MarkableFluidTank output1) {
        public HeatExchangerTanks(Runnable onChanged) { this(new MarkableFluidTank(inputTankCapacity(), v -> onChanged.run()), new MarkableFluidTank(inputTankCapacity(), v -> onChanged.run()), new MarkableFluidTank(outputTankCapacity(), v -> onChanged.run()), new MarkableFluidTank(outputTankCapacity(), v -> onChanged.run())); }

        public CompoundTag toNBT() {
            CompoundTag tag = new CompoundTag();
            tag.put("input0", this.input0.writeToNBT(new CompoundTag()));
            tag.put("input1", this.input1.writeToNBT(new CompoundTag()));
            tag.put("output0", this.output0.writeToNBT(new CompoundTag()));
            tag.put("output1", this.output1.writeToNBT(new CompoundTag()));
            return tag;
        }

        public void readNBT(CompoundTag tag) {
            this.input0.readFromNBT(tag.getCompound("input0"));
            this.input1.readFromNBT(tag.getCompound("input1"));
            this.output0.readFromNBT(tag.getCompound("output0"));
            this.output1.readFromNBT(tag.getCompound("output1"));
        }
    }

    private static void loadPois(List<PoIJSONSchema> pois) {
        REDSTONE_POI = MultiblockPOIHelper.getPosList(pois, "redstone0").get(0);
        COMPARATOR_POSITIONS = MultiblockPOIHelper.getPosList(pois, "comparator0");
        INPUT_FLUID_0_POIS = MultiblockPOIHelper.getPosList(pois, "fluid_input0");
        INPUT_FLUID_1_POIS = MultiblockPOIHelper.getPosList(pois, "fluid_input1");
        OUTPUT_FLUID_0_POIS = MultiblockPOIHelper.getPosList(pois, "fluid_output0");
        OUTPUT_FLUID_1_POIS = MultiblockPOIHelper.getPosList(pois, "fluid_output1");
        ENERGY_INPUT_POIS = MultiblockPOIHelper.getPosList(pois, "energy_input0");
        SOUND_POIS = MultiblockPOIHelper.getPosList(pois, "sound0");
        INPUT_FLUID_POIS = ImmutableList.<BlockPos>builder().addAll(INPUT_FLUID_0_POIS).addAll(INPUT_FLUID_1_POIS).build();
        INPUT_FLUID_0_FACING = MultiblockPOIHelper.getFacing(pois, "fluid_input0");
        INPUT_FLUID_1_FACING = MultiblockPOIHelper.getFacing(pois, "fluid_input1");
        OUTPUT_FLUID_0_FACING = MultiblockPOIHelper.getFacing(pois, "fluid_output0");
        OUTPUT_FLUID_1_FACING = MultiblockPOIHelper.getFacing(pois, "fluid_output1");
        ENERGY_INPUT_FACING = MultiblockPOIHelper.getFacing(pois, "energy_input0");
    }

    private static class HeatExchangerProcess extends MultiblockProcessInMachine<HeatExchangerRecipe> {
        public HeatExchangerProcess(HeatExchangerRecipe recipe) { super(recipe); }

        public HeatExchangerProcess(BiFunction<Level, ResourceLocation, HeatExchangerRecipe> getRecipe, CompoundTag data) { super(getRecipe, data); }

        @Override public void doProcessTick(ProcessContext.ProcessContextInMachine<HeatExchangerRecipe> context, IMultiblockLevel level) {
            HeatExchangerRecipe recipe = getLevelData(level.getRawLevel()).recipe();
            if (recipe == null || (this.processTick == 0 && drainFails(context, recipe))) {
                this.clearProcess = true;
                return;
            }
            super.doProcessTick(context, level);
        }

        private static boolean drainFails(ProcessContext.ProcessContextInMachine<HeatExchangerRecipe> context, HeatExchangerRecipe recipe) {
            IFluidTank[] tanks = context.getInternalTanks();
            if (recipe.input1 == null || recipe.input1.getAmount() <= 0) { return ProcessUtils.drainFails(tanks[0], recipe.input0.getAmount(), recipe.input0::testIgnoringAmount); }
            return ProcessUtils.drainFails(tanks[0], recipe.input0.getAmount(), recipe.input0::testIgnoringAmount, tanks[1], recipe.input1.getAmount(), recipe.input1::testIgnoringAmount);
        }

        @Override public boolean canProcess(ProcessContext.ProcessContextInMachine<HeatExchangerRecipe> context, Level level) {
            LevelDependentData<HeatExchangerRecipe> levelData = getLevelData(level);
            if (levelData.recipe() == null) { return true; }
            return context.getEnergy().extractEnergy(levelData.energyPerTick(), true) == levelData.energyPerTick();
        }

        @Override protected void processFinish(ProcessContext.ProcessContextInMachine<HeatExchangerRecipe> context, IMultiblockLevel level) {
            super.processFinish(context, level);
            HeatExchangerRecipe recipe = getRecipe(level.getRawLevel());
            if (recipe == null) { return; }
            HeatExchangerLogic.HeatExchangerTanks tanks = ((HeatExchangerLogic.State) context).tanks;
            ProcessUtils.fillOutput(tanks.output0(), recipe.output0);
            ProcessUtils.fillOutput(tanks.output1(), recipe.output1);
        }

        public int getCurrentTick() { return processTick; }
    }
}
