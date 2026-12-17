package mctmods.immersivetechnology.core.registration;

import mctmods.immersivetechnology.common.blocks.connectors.logic.TimerBlockEntity;
import mctmods.immersivetechnology.common.blocks.metal.logic.*;
import mctmods.immersivetechnology.common.blocks.metal.logic.AdvancedCokeOvenBaseheaterBlockEntity;
import mctmods.immersivetechnology.common.blocks.metal.logic.FluidValveBlockEntity;
import mctmods.immersivetechnology.common.blocks.metal.logic.LoadControllerBlockEntity;
import mctmods.immersivetechnology.common.blocks.metal.logic.StackLimiterBlockEntity;
import mctmods.immersivetechnology.common.blocks.wooden.logic.CrateBlockEntity;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.ICMods;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@SuppressWarnings("ConstantConditions") public class BlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Reference.MODID);
    private static final DeferredRegister<BlockEntityType<?>> REGISTER_IE = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Reference.MODID);
    private static final DeferredRegister<BlockEntityType<?>> REGISTER_CONTENT = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Reference.MODID);


    public static final RegistryObject<BlockEntityType<AdvancedCokeOvenBaseheaterBlockEntity>> ADVANCED_COKE_OVEN_BASEHEATER = REGISTER.register(
            "advanced_coke_oven_baseheater",
            () -> BlockEntityType.Builder.of(AdvancedCokeOvenBaseheaterBlockEntity::new, ModBlocks.Metal.ADVANCED_COKE_OVEN_BASEHEATER.get()).build(null)
    );

    public static final RegistryObject<BlockEntityType<CrateBlockEntity>> CRATE_CREATIVE = REGISTER.register(
            "crate_creative",
            () -> BlockEntityType.Builder.of(CrateBlockEntity::new, ModBlocks.Wooden.CRATE_CREATIVE.get()).build(null)
    );



    public static final RegistryObject<BlockEntityType<TrashEnergyBlockEntity>> TRASH_ENERGY = REGISTER.register(
            "trash_energy",
            () -> BlockEntityType.Builder.of(TrashEnergyBlockEntity::new, ModBlocks.Metal.TRASH_ENERGY.get()).build(null)
    );

    public static final RegistryObject<BlockEntityType<TrashFluidBlockEntity>> TRASH_FLUID = REGISTER.register(
            "trash_fluid",
            () -> BlockEntityType.Builder.of(TrashFluidBlockEntity::new, ModBlocks.Metal.TRASH_FLUID.get()).build(null)
    );

    public static final RegistryObject<BlockEntityType<TrashItemBlockEntity>> TRASH_ITEM = REGISTER.register(
            "trash_item",
            () -> BlockEntityType.Builder.of(TrashItemBlockEntity::new, ModBlocks.Metal.TRASH_ITEM.get()).build(null)
    );

    public static final RegistryObject<BlockEntityType<FluidValveBlockEntity>> VALVE_FLUID = REGISTER_CONTENT.register(
            "valve_fluid",
            () -> BlockEntityType.Builder.of(FluidValveBlockEntity::new, ModBlocks.Metal.VALVE_FLUID.get()).build(null)
    );

    public static final RegistryObject<BlockEntityType<LoadControllerBlockEntity>> VALVE_LOAD = REGISTER_CONTENT.register(
            "valve_load",
            () -> BlockEntityType.Builder.of(LoadControllerBlockEntity::new, ModBlocks.Metal.VALVE_LOAD.get()).build(null)
    );

    public static final RegistryObject<BlockEntityType<StackLimiterBlockEntity>> VALVE_LIMITER = REGISTER_CONTENT.register(
            "valve_limiter",
            () -> BlockEntityType.Builder.of(StackLimiterBlockEntity::new, ModBlocks.Metal.VALVE_LIMITER.get()).build(null)
    );

    public static final RegistryObject<BlockEntityType<TimerBlockEntity>> CONNECTOR_TIMER = REGISTER_IE.register(
            "connector_timer",
            () -> BlockEntityType.Builder.of(TimerBlockEntity::new, ModBlocks.Connector.CONNECTOR_TIMER.get()).build(null)
    );

    public static void init(IEventBus event) {
        REGISTER.register(event);
        if (ICMods.ieContent()) { REGISTER_CONTENT.register(event); }
        if (ICMods.immersiveEngineering()) { REGISTER_IE.register(event); }
    }
}
