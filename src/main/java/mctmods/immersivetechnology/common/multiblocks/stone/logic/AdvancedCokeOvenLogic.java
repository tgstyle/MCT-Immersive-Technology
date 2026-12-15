package mctmods.immersivetechnology.common.multiblocks.stone.logic;

import mctmods.immersivetechnology.common.blocks.metal.logic.AdvancedCokeOvenBaseHeaterBlockEntity;
import mctmods.immersivetechnology.core.lib.Reference;
import mctmods.immersivetechnology.common.multiblocks.stone.recipe.AdvancedCokeOvenRecipe;
import mctmods.immersivetechnology.core.config.ServerConfig;
import mctmods.immersivetechnology.core.registration.Sounds;
import mctmods.immersivetechnology.core.util.SyncFlag;
import mctmods.immersivetechnology.core.util.IDisplaySyncState;
import mctmods.immersivetechnology.core.util.ItemOutputs;

import com.google.common.collect.ImmutableList;
import com.immersiveconvergence.ImmersiveConvergence;
import com.immersiveconvergence.api.client.MachineSound;
import com.immersiveconvergence.core.registration.ICParticles;
import com.immersiveconvergence.api.multiblock.ShapeData;
import com.immersiveconvergence.api.crafting.ICCokeOvenRecipe;
import com.immersiveconvergence.api.energy.ICEnergyStorageAveraging;
import com.immersiveconvergence.api.integration.DisplayLines;
import com.immersiveconvergence.api.multiblock.BurnProcessHandler;
import com.immersiveconvergence.api.multiblock.IDataReloadAware;
import com.immersiveconvergence.api.multiblock.IFluidOutputPump;
import com.immersiveconvergence.api.multiblock.IProcessContext;
import com.immersiveconvergence.api.multiblock.MultiblockPOIHelper;
import com.immersiveconvergence.api.multiblock.PoIJSONSchema;
import com.immersiveconvergence.api.multiblock.blocks.component.IClientTickableComponent;
import com.immersiveconvergence.api.multiblock.blocks.component.IMultiblockComponent;
import com.immersiveconvergence.api.multiblock.blocks.component.IServerTickableComponent;
import com.immersiveconvergence.api.multiblock.blocks.component.RedstoneControl;
import com.immersiveconvergence.api.multiblock.blocks.env.IInitialMultiblockContext;
import com.immersiveconvergence.api.multiblock.blocks.env.IMultiblockContext;
import com.immersiveconvergence.api.multiblock.blocks.env.IMultiblockLevel;
import com.immersiveconvergence.api.multiblock.blocks.logic.IMultiblockLogic;
import com.immersiveconvergence.api.multiblock.blocks.util.CapabilityPosition;
import com.immersiveconvergence.api.multiblock.blocks.util.MultiblockFace;
import com.immersiveconvergence.api.multiblock.blocks.util.ShapeType;
import com.immersiveconvergence.api.multiblock.process.MultiblockProcessInMachine;
import com.immersiveconvergence.api.multiblock.process.MultiblockProcessor;
import com.immersiveconvergence.api.multiblock.process.ProcessContext;
import com.immersiveconvergence.api.util.ConstrainedItemHandler;
import com.immersiveconvergence.api.util.ICFluidUtils;
import com.immersiveconvergence.api.util.ICUtils;
import com.immersiveconvergence.api.util.MarkableFluidTank;
import com.immersiveconvergence.api.util.MultiBlockInventoryUtils;
import com.immersiveconvergence.api.util.MultiTankFluidHandler;
import com.immersiveconvergence.api.util.RecipeCache;
import com.immersiveconvergence.api.util.SlotRangeItemHandler;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.IFluidTank;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

public class AdvancedCokeOvenLogic implements IMultiblockLogic<AdvancedCokeOvenLogic.State>, IServerTickableComponent<AdvancedCokeOvenLogic.State>, IClientTickableComponent<AdvancedCokeOvenLogic.State>, IFluidOutputPump<AdvancedCokeOvenLogic.State> {
    public static final int SLOT_INPUT = 0;
    public static final int SLOT_OUTPUT = 1;
    public static final int SLOT_EMPTY_CONTAINER = 2;
    public static final int SLOT_FILLED_CONTAINER = 3;
    public static CapabilityPosition OUTPUT_FLUID_POI;
    public static MultiblockFace ITEM_OUTPUT_POI;
    public static MultiblockFace ITEM_INPUT_POI;
    public static BlockPos SMOKE_POI;
    public static BlockPos SOUND_POI;
    public static List<BlockPos> COMPARATOR_POSITIONS;
    public static BlockPos BASEHEATER0_POI;
    public static BlockPos BASEHEATER1_POI;

    static { ShapeData.readPois(Reference.class, Reference.MODID,"advanced_coke_oven", AdvancedCokeOvenLogic::loadPois); }

    public static int tankCapacity() { return ServerConfig.advancedCokeOvenTankCapacity; }

    @Override public void tickClient(IMultiblockContext<State> ctx) {
        State state = ctx.getState();
        IMultiblockLevel level = ctx.getLevel();
        if (!state.active) {
            state.isSoundPlaying = () -> false;
            return;
        }
        Vec3 particlePos = level.toAbsolute(new Vec3(SMOKE_POI.getX() + 0.5, SMOKE_POI.getY() + 0.9, SMOKE_POI.getZ() + 0.5));
        if (ImmersiveConvergence.proxy.particlesVisible(particlePos)) { level.getRawLevel().addAlwaysVisibleParticle(ICParticles.CAMPFIRE_SMOKE.get(), particlePos.x, particlePos.y, particlePos.z, ICUtils.RANDOM.nextDouble(-0.00625, 0.00625), 0.05, ICUtils.RANDOM.nextDouble(-0.00625, 0.00625)); }
        Vec3 soundPos = level.toAbsolute(Vec3.atCenterOf(SOUND_POI));
        if (ImmersiveConvergence.proxy.attenuated(soundPos, 8, 1) > 0.01f && !state.isSoundPlaying.getAsBoolean()) { state.isSoundPlaying = MachineSound.startSound(() -> state.active, ctx.isValid(), soundPos, Sounds.advancedCokeOven, () -> ImmersiveConvergence.proxy.attenuated(soundPos, 8, 1), () -> 1f); }
    }

    @Override public void tickServer(IMultiblockContext<State> ctx) {
        State state = ctx.getState();
        Level level = ctx.getLevel().getRawLevel();
        boolean prevTanksDirty = state.tanksDirty;
        boolean wasActive = state.active;
        state.processor.tickServer(state, ctx.getLevel(), state.rsState.isEnabled(ctx));
        tryEnqueueProcess(state, level, state.recipeGetter.apply(level, state.inventory.getStackInSlot(SLOT_INPUT)));
        state.active = !state.processor.getQueue().isEmpty();
        ICFluidUtils.fillFluidContainer(state.tanks.output, SLOT_EMPTY_CONTAINER, SLOT_FILLED_CONTAINER, state.inventory);
        pumpOutputs(ctx);
        ItemOutputs.eject(state.inventory, state.outputRef, SLOT_OUTPUT, SLOT_FILLED_CONTAINER);
        var queue = state.processor.getQueue();
        int newComparatorValue = 0;
        int newPercent = -1;
        if (!queue.isEmpty()) {
            int maxTicks = queue.getFirst().getMaxTicks(level);
            newComparatorValue = maxTicks > 0 ? (15 * queue.getFirst().processTick) / maxTicks : 0;
            newPercent = maxTicks > 0 ? queue.getFirst().processTick * 100 / maxTicks : 0;
        }
        boolean percentChanged = newPercent != state.processPercent;
        if (percentChanged) { state.processPercent = newPercent; }
        boolean comparatorChanged = ctx.updateComparatorOutputs(state.lastComparatorValue, newComparatorValue, COMPARATOR_POSITIONS);
        state.lastComparatorValue = newComparatorValue;
        state.syncFlag.flush(ctx, wasActive != state.active || prevTanksDirty != state.tanksDirty || percentChanged || comparatorChanged);
    }

    @Override public List<BlockPos> getOutputPositions() { return List.of(OUTPUT_FLUID_POI.posInMultiblock()); }

    @Override public Direction getOutputDirection(IMultiblockContext<State> ctx) { return ctx.getLevel().toAbsolute(OUTPUT_FLUID_POI.side()); }

    @Override public List<MarkableFluidTank> getOutputTanks(State state) { return ImmutableList.of(state.tanks.output); }

    private static void tryEnqueueProcess(State state, Level level, @Nullable RecipeHolder<AdvancedCokeOvenRecipe> recipeHolder) {
        if (recipeHolder == null || state.processor.getQueueSize() >= state.processor.getMaxQueueSize()) { return; }
        AdvancedCokeOvenRecipe recipe = recipeHolder.value();
        if (state.inventory.getStackInSlot(SLOT_INPUT).getCount() < recipe.input.getCount() || ItemOutputs.overflows(state.inventory.getStackInSlot(SLOT_OUTPUT), recipe.itemOutput.get())) { return; }
        if (state.tanks.output.getFluidAmount() + recipe.creosoteOutput > state.tanks.output.getCapacity()) { return; }
        ItemStack input = state.inventory.getStackInSlot(SLOT_INPUT);
        if (state.processor.addProcessToQueue(new AdvancedCokeOvenProcess(recipeHolder), level, false)) { state.inventory.setStackInSlot(SLOT_INPUT, input.copyWithCount(input.getCount() - recipe.input.getCount())); }
    }

    @Override public void registerCapabilities(IMultiblockComponent.CapabilityRegistrar<State> register) {
        register.register(Capabilities.ItemHandler.BLOCK, (state, position) -> {
            if (ITEM_INPUT_POI.posInMultiblock().equals(position.posInMultiblock()) && (position.side() == null || position.side() == ITEM_INPUT_POI.face())) { return state.itemInputCap; }
            if (ITEM_OUTPUT_POI.posInMultiblock().equals(position.posInMultiblock()) && (position.side() == null || position.side() == ITEM_OUTPUT_POI.face())) { return state.itemOutputCap; }
            return state.inventory;
        });
        register.register(Capabilities.FluidHandler.BLOCK, (state, position) -> position.posInMultiblock().equals(OUTPUT_FLUID_POI.posInMultiblock()) && (position.side() == null || position.side() == OUTPUT_FLUID_POI.side()) ? state.fluidCap : null);
    }

    @Override public void dropExtraItems(State state, Consumer<ItemStack> drop) { MultiBlockInventoryUtils.dropItems(state.inventory, drop); }

    @Override public State createInitialState(IInitialMultiblockContext<State> ctx) { return new State(ctx); }

    @Override public Function<BlockPos, VoxelShape> shapeGetter(ShapeType shapeType) { return ShapeData.get(Reference.class, Reference.MODID,"advanced_coke_oven").getter; }

    @Override public ItemInteractionResult click(IMultiblockContext<State> ctx, BlockPos posInMultiblock, Player player, InteractionHand hand, BlockHitResult absoluteHit, boolean isClient) { return ItemInteractionResult.SUCCESS; }

    public static class State implements IDisplaySyncState, ContainerData, IProcessContext.IProcessContextInMachine<AdvancedCokeOvenRecipe>, BurnProcessHandler.IFurnaceEnvironment, IDataReloadAware {
        public static final int MAX_PROCESS_TIME = 0;
        public static final int REMAINING_PROCESS_TIME = 1;
        public static final int NUM_SLOTS = 2;
        public final BiFunction<Level, ItemStack, RecipeHolder<AdvancedCokeOvenRecipe>> recipeGetter = RecipeCache.cached(AdvancedCokeOvenRecipe::findRecipe);
        public final RedstoneControl.RSState rsState = RedstoneControl.RSState.enabledByDefault();
        public boolean active;
        public final AdvancedCokeOvenTank tanks;
        private final IFluidTank[] tankArray;
        public final ConstrainedItemHandler inventory;
        private final MultiblockProcessor.InMachineProcessor<AdvancedCokeOvenRecipe> processor;
        public final IFluidHandler fluidCap;
        public final IItemHandler itemOutputCap;
        public final IItemHandler itemInputCap;
        private Supplier<IItemHandler> outputRef;
        public BooleanSupplier isSoundPlaying = () -> false;
        private final ICEnergyStorageAveraging energy = new ICEnergyStorageAveraging(0);
        public boolean tanksDirty = false;
        public int lastComparatorValue = -1;
        public int processPercent = -1;
        private final SyncFlag syncFlag = new SyncFlag();

        public State(IInitialMultiblockContext<State> ctx) {
            Runnable markDirty = ctx.getMarkDirtyRunnable();
            Runnable onChanged = () -> {
                syncFlag.mark();
                this.tanksDirty = true;
            };
            this.tanks = new AdvancedCokeOvenTank(v -> onChanged.run());
            this.tankArray = new IFluidTank[]{tanks.output};
            this.inventory = new ConstrainedItemHandler(List.of(ConstrainedItemHandler.IOConstraint.input(i -> AdvancedCokeOvenRecipe.findRecipe(ctx.levelSupplier().get(), i, null) != null), ConstrainedItemHandler.IOConstraint.OUTPUT, ConstrainedItemHandler.IOConstraint.FLUID_INPUT, ConstrainedItemHandler.IOConstraint.OUTPUT), onChanged);
            this.processor = new MultiblockProcessor.InMachineProcessor<>(1, 0f, 1, markDirty, AdvancedCokeOvenRecipe::getById);
            this.fluidCap = new MultiTankFluidHandler(tanks.output, true, false, null);
            this.itemOutputCap = new SlotRangeItemHandler(inventory, false, true, List.of(new SlotRangeItemHandler.IntRange(SLOT_OUTPUT, SLOT_OUTPUT + 1), new SlotRangeItemHandler.IntRange(SLOT_FILLED_CONTAINER, SLOT_FILLED_CONTAINER + 1)));
            this.itemInputCap = new SlotRangeItemHandler(inventory, true, false, List.of(new SlotRangeItemHandler.IntRange(SLOT_INPUT, SLOT_INPUT + 1)));
            bindOutputs(ctx);
        }

        @Override public void onDataReload(IInitialMultiblockContext<?> context) {
            lastComparatorValue = -1;
            bindOutputs(context);
        }

        private void bindOutputs(IInitialMultiblockContext<?> context) { this.outputRef = context.getCapabilityAt(Capabilities.ItemHandler.BLOCK, ITEM_OUTPUT_POI); }

        @Override public boolean isActive() { return active; }

        @Override public void writeSaveNBT(CompoundTag nbt, HolderLookup.Provider provider) {
            nbt.put("tanks", tanks.toNBT(provider));
            nbt.put("processor", processor.toNBT());
            nbt.put("inventory", inventory.serializeNBT(provider));
            nbt.putBoolean("active", active);
            CompoundTag rsTag = new CompoundTag();
            rsState.writeSaveNBT(rsTag, provider);
            nbt.put("rsState", rsTag);
        }

        @Override public void readSaveNBT(CompoundTag nbt, HolderLookup.Provider provider) {
            tanks.readNBT(nbt.getCompound("tanks"), provider);
            processor.fromNBT(nbt.getList("processor", Tag.TAG_COMPOUND), AdvancedCokeOvenProcess::new);
            inventory.deserializeNBT(provider, nbt.getCompound("inventory"));
            active = nbt.getBoolean("active");
            if (nbt.contains("rsState", Tag.TAG_COMPOUND)) { rsState.readSaveNBT(nbt.getCompound("rsState"), provider); }
            tanksDirty = false;
        }

        @Override public void writeDisplaySyncNBT(CompoundTag nbt, HolderLookup.Provider provider) {
            nbt.putBoolean("active", active);
            nbt.put("tanks", tanks.toNBT(provider));
            nbt.putInt("processPercent", processPercent);
        }

        @Override public void readDisplaySyncNBT(CompoundTag nbt, HolderLookup.Provider provider) {
            active = nbt.getBoolean("active");
            tanks.readNBT(nbt.getCompound("tanks"), provider);
            processPercent = nbt.contains("processPercent") ? nbt.getInt("processPercent") : -1;
            tanksDirty = false;
        }

        @Override public void addDisplayLines(Level level, DisplayLines lines) { if (processPercent >= 0) { lines.percent(processPercent); } }

        @Override public int get(int index) {
            if (processor.getQueue().isEmpty()) { return 0; }
            AdvancedCokeOvenProcess process = (AdvancedCokeOvenProcess) processor.getQueue().getFirst();
            return switch (index) {
                case MAX_PROCESS_TIME -> process.getMaxProcessTime();
                case REMAINING_PROCESS_TIME -> process.getMaxProcessTime() - process.getCurrentProcessTime();
                default -> throw new IllegalArgumentException("Unknown index " + index);
            };
        }

        @Override public void set(int index, int value) {
            if (processor.getQueue().isEmpty()) { return; }
            if (index != MAX_PROCESS_TIME && index != REMAINING_PROCESS_TIME) { throw new IllegalArgumentException("Unknown index " + index); }
        }

        @Override public int getCount() { return NUM_SLOTS; }

        @Override public ICEnergyStorageAveraging getEnergyStorage() { return energy; }

        @Override public IFluidTank[] getInternalTanks() { return tankArray; }

        @Override public int[] getOutputSlots() { return new int[]{SLOT_OUTPUT}; }

        @Override public int[] getOutputTanks() { return new int[]{0}; }

        @Override public IItemHandlerModifiable getInventory() { return inventory; }

        @Override public double getProcessSpeed(IMultiblockLevel level) {
            int heaters = activeHeater(level, BASEHEATER0_POI) + activeHeater(level, BASEHEATER1_POI);
            return (ServerConfig.advancedCokeOvenSpeedBase + heaters * ServerConfig.advancedCokeOvenBaseheaterSpeedIncrease) * (1 + heaters * (ServerConfig.advancedCokeOvenBaseheaterSpeedMultiplier - 1));
        }

        private static int activeHeater(IMultiblockLevel level, BlockPos poi) { return level.getRawLevel().getBlockEntity(level.toAbsolute(poi)) instanceof AdvancedCokeOvenBaseHeaterBlockEntity heater && heater.doSpeedup() ? 1 : 0; }
    }

    public record AdvancedCokeOvenTank(MarkableFluidTank output) {
        public AdvancedCokeOvenTank(Consumer<Void> markDirty) { this(new MarkableFluidTank(tankCapacity(), markDirty)); }

        public static AdvancedCokeOvenTank makeClient() { return new AdvancedCokeOvenTank(v -> {}); }

        public CompoundTag toNBT(HolderLookup.Provider provider) {
            CompoundTag tag = new CompoundTag();
            tag.put("out", this.output.writeToNBT(provider, new CompoundTag()));
            return tag;
        }

        public void readNBT(CompoundTag tag, HolderLookup.Provider provider) { this.output.readFromNBT(provider, tag.getCompound("out")); }
    }

    private static void loadPois(List<PoIJSONSchema> pois) {
        OUTPUT_FLUID_POI = new CapabilityPosition(MultiblockPOIHelper.getPosList(pois, "fluid_output0").getFirst(), MultiblockPOIHelper.getFacing(pois, "fluid_output0"));
        ITEM_OUTPUT_POI = new MultiblockFace(MultiblockPOIHelper.getFacing(pois, "item_output0"), MultiblockPOIHelper.getPosList(pois, "item_output0").getFirst());
        ITEM_INPUT_POI = new MultiblockFace(MultiblockPOIHelper.getFacing(pois, "item_input0"), MultiblockPOIHelper.getPosList(pois, "item_input0").getFirst());
        SMOKE_POI = MultiblockPOIHelper.getPosList(pois, "smoke0").getFirst();
        SOUND_POI = MultiblockPOIHelper.getPosList(pois, "sound0").getFirst();
        COMPARATOR_POSITIONS = MultiblockPOIHelper.getPosList(pois, "comparator0");
        BASEHEATER0_POI = MultiblockPOIHelper.getPosList(pois, "baseheater0").getFirst();
        BASEHEATER1_POI = MultiblockPOIHelper.getPosList(pois, "baseheater1").getFirst();
    }

    private static class AdvancedCokeOvenProcess extends MultiblockProcessInMachine<AdvancedCokeOvenRecipe> {
        private float tickRemainder;
        private final int maxProcessTime;

        public AdvancedCokeOvenProcess(RecipeHolder<AdvancedCokeOvenRecipe> recipeHolder) {
            super(recipeHolder, 0);
            this.maxProcessTime = recipeHolder.value().getTotalProcessTime();
        }

        public AdvancedCokeOvenProcess(BiFunction<Level, ResourceLocation, AdvancedCokeOvenRecipe> getRecipe, CompoundTag data) {
            super(getRecipe, data);
            if (data.contains("processTick")) {
                float saved = data.getFloat("processTick");
                this.processTick = (int) saved;
                this.tickRemainder = saved - this.processTick;
            }
            else { this.tickRemainder = data.getFloat("tickRemainder"); }
            this.maxProcessTime = data.getInt("maxProcessTime");
        }

        @Override protected void writeExtraDataToNBT(CompoundTag nbt) {
            super.writeExtraDataToNBT(nbt);
            nbt.putFloat("tickRemainder", tickRemainder);
            nbt.putInt("maxProcessTime", maxProcessTime);
        }

        @Override public void doProcessTick(ProcessContext.ProcessContextInMachine<AdvancedCokeOvenRecipe> context, IMultiblockLevel level) {
            if (getRecipe(level.getRawLevel()) == null) {
                this.clearProcess = true;
                return;
            }
            BurnProcessHandler.IFurnaceEnvironment env = (BurnProcessHandler.IFurnaceEnvironment) context;
            float total = this.tickRemainder + (float) env.getProcessSpeed(level);
            int wholeTicks = (int) total;
            this.tickRemainder = total - wholeTicks;
            this.processTick += wholeTicks;
            if (this.processTick >= this.maxProcessTime) {
                processFinish(context, level);
                this.clearProcess = true;
            }
        }

        @Override public boolean canProcess(ProcessContext.ProcessContextInMachine<AdvancedCokeOvenRecipe> context, Level level) { return true; }

        @Override protected void processFinish(ProcessContext.ProcessContextInMachine<AdvancedCokeOvenRecipe> context, IMultiblockLevel level) {
            AdvancedCokeOvenRecipe recipe = getRecipe(level.getRawLevel());
            if (recipe == null) { return; }
            ItemOutputs.merge(context.getInventory(), AdvancedCokeOvenLogic.SLOT_OUTPUT, recipe.itemOutput.get().copy());
            context.getInternalTanks()[0].fill(new FluidStack(ICCokeOvenRecipe.creosote(),recipe.creosoteOutput), FluidAction.EXECUTE);
        }

        public int getCurrentProcessTime() { return this.processTick; }

        public int getMaxProcessTime() { return maxProcessTime; }
    }
}
