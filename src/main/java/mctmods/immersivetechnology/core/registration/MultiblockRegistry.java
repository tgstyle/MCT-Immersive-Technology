package mctmods.immersivetechnology.core.registration;

import mctmods.immersivetechnology.common.multiblocks.metal.*;
import mctmods.immersivetechnology.common.multiblocks.metal.logic.*;
import mctmods.immersivetechnology.common.multiblocks.metal.logic.BoilerLiquidLogic.BoilerLiquidProcess;
import mctmods.immersivetechnology.common.multiblocks.metal.logic.BoilerSolidLogic.BoilerSolidProcess;
import mctmods.immersivetechnology.common.multiblocks.stone.AdvancedCokeOven;
import mctmods.immersivetechnology.common.multiblocks.stone.CoolingTower;
import mctmods.immersivetechnology.common.multiblocks.stone.logic.AdvancedCokeOvenLogic;
import mctmods.immersivetechnology.common.multiblocks.stone.logic.CoolingTowerLogic;
import mctmods.immersivetechnology.common.multiblocks.gui.helper.MultiblockGui;
import mctmods.immersivetechnology.core.lib.Reference;

import com.immersiveconvergence.api.block.ModBlockItem;
import com.immersiveconvergence.api.multiblock.ClearTank;
import com.immersiveconvergence.api.multiblock.ClearTankRegistry;
import com.immersiveconvergence.api.multiblock.MultiblockHandler;
import com.immersiveconvergence.api.multiblock.TemplateMultiblock;
import com.immersiveconvergence.api.multiblock.blocks.MultiblockRegistration;
import com.immersiveconvergence.api.multiblock.blocks.logic.IMultiblockLogic;
import com.immersiveconvergence.api.multiblock.blocks.logic.IMultiblockState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import java.util.HashMap;
import java.util.List;
import java.util.function.Function;
import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.MultiblockPartBlockNonMirror;
import com.immersiveconvergence.api.multiblock.MultiblockPartBlockWithMirror;
import com.immersiveconvergence.api.multiblock.MultiblockPartBlockWithMirrorActive;
import com.immersiveconvergence.api.multiblock.MultiblockBuilder;

public class MultiblockRegistry {
    public static HashMap<String, MultiblockRegistration<?>> MB_REGISTRY_MAP = new HashMap<>();
    public static final HashMap<String, TemplateMultiblock> MB_TEMPLATE_MAP = new HashMap<>();
    public static Function<String, TemplateMultiblock> getMBTemplate = MB_TEMPLATE_MAP::get;
    private static volatile boolean INITIALIZED = false;

    private static <T extends MultiblockHandler.IMultiblock> T registerMultiblock(T multiblock) { return com.immersiveconvergence.api.multiblock.MultiblockRegistry.register(multiblock); }

    private static void registerMB(String registry_name, MachineTemplateMultiblock block, MultiblockRegistration<?> registration) {
        block.setLogic(registration);
        registerMultiblockTemplate(registry_name, block);
        MB_REGISTRY_MAP.put(registry_name, registration);
    }

    public static void registerMultiblockTemplate(String registry_name, TemplateMultiblock template) { MB_TEMPLATE_MAP.put(registry_name, registerMultiblock(template)); }

    private static <S extends IMultiblockState> MultiblockBuilder<S> base(IMultiblockLogic<S> logic, String name) { return new MultiblockBuilder<>(logic, Reference.rl(name)); }

    private static <S extends IMultiblockState> MultiblockBuilder<S> complete(MultiblockBuilder<S> builder) { return builder.customBEs(BlockEntities.REGISTER); }

    public static <S extends IMultiblockState> MultiblockBuilder<S> stone(IMultiblockLogic<S> logic, String name) { return complete(base(logic, name).customBlock(ModBlocks.REGISTER, ModItems.REGISTER, r -> new MultiblockPartBlockWithMirror<>(ModBlocks.STONE_PROPERTIES_NO_OCCLUSION.get(), r), ModBlockItem::new)); }

    public static <S extends IMultiblockState> MultiblockBuilder<S> stoneNoMirror(IMultiblockLogic<S> logic, String name) { return complete(base(logic, name).notMirrored().customBlock(ModBlocks.REGISTER, ModItems.REGISTER, r -> new MultiblockPartBlockNonMirror<>(ModBlocks.STONE_PROPERTIES_NO_OCCLUSION.get(), r), ModBlockItem::new)); }

    public static <S extends IMultiblockState> MultiblockBuilder<S> metal(IMultiblockLogic<S> logic, String name) { return complete(base(logic, name).customBlock(ModBlocks.REGISTER, ModItems.REGISTER, r -> new MultiblockPartBlockWithMirror<>(ModBlocks.METAL_PROPERTIES_NO_OCCLUSION.get(), r), ModBlockItem::new)); }

    public static <S extends IMultiblockState> MultiblockBuilder<S> metalNoMirror(IMultiblockLogic<S> logic, String name) { return complete(base(logic, name).notMirrored().customBlock(ModBlocks.REGISTER, ModItems.REGISTER, r -> new MultiblockPartBlockNonMirror<>(ModBlocks.METAL_PROPERTIES_NO_OCCLUSION.get(), r), ModBlockItem::new)); }

    public static <S extends IMultiblockState> MultiblockBuilder<S> metalWithActive(IMultiblockLogic<S> logic, String name) { return complete(base(logic, name).customBlock(ModBlocks.REGISTER, ModItems.REGISTER, r -> new MultiblockPartBlockWithMirrorActive<>(ModBlocks.METAL_PROPERTIES_NO_OCCLUSION.get(), r), ModBlockItem::new)); }

    public static final MultiblockRegistration<AdvancedCokeOvenLogic.State> ADVANCED_COKE_OVEN =
            stoneNoMirror(new AdvancedCokeOvenLogic(), "advanced_coke_oven")
                    .structure(() -> AdvancedCokeOven.INSTANCE)
                    .component(new MultiblockGui<>(MenuTypes.ADVANCED_COKE_OVEN_MENU))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<AlternatorLogic.State> ALTERNATOR =
            metalNoMirror(new AlternatorLogic(), "alternator")
                    .structure(() -> Alternator.INSTANCE)
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<BoilerLiquidLogic.State> BOILER_LIQUID =
            metal(new BoilerLiquidLogic(), "boiler_liquid")
                    .structure(() -> BoilerLiquid.INSTANCE)
                    .redstone(s -> s.rsState, () -> BoilerLiquidLogic.REDSTONE_POI)
                    .component(new BoilerLiquidProcess())
                    .component(new ClearTank<>(() -> BoilerLiquidLogic.INPUT_FLUID_POIS, s -> s.tanks.input1().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .component(new MultiblockGui<>(MenuTypes.BOILER_LIQUID_MENU))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<BoilerSolidLogic.State> BOILER_SOLID =
            metalWithActive(new BoilerSolidLogic(), "boiler_solid")
                    .structure(() -> BoilerSolid.INSTANCE)
                    .redstone(s -> s.rsState, () -> BoilerSolidLogic.REDSTONE_POI)
                    .component(new BoilerSolidProcess())
                    .component(new MultiblockGui<>(MenuTypes.BOILER_SOLID_MENU))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<BoilerTankLogic.State> BOILER_TANK =
            metal(new BoilerTankLogic(), "boiler_tank")
                    .structure(() -> BoilerTank.INSTANCE)
                    .component(new ClearTank<>(() -> BoilerTankLogic.INPUT_FLUID_POIS, s -> s.tanks.input().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .component(new MultiblockGui<>(MenuTypes.BOILER_TANK_MENU))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<Co2CollectorLogic.State> CO2_COLLECTOR =
            metalNoMirror(new Co2CollectorLogic(), "co2_collector")
                    .structure(() -> Co2Collector.INSTANCE)
                    .component(new ClearTank<>(() -> Co2CollectorLogic.OUTPUT_POSITIONS, s -> { s.flue.drain(Integer.MAX_VALUE, FluidAction.EXECUTE); s.co2.drain(Integer.MAX_VALUE, FluidAction.EXECUTE); }, Component.translatable(ClearTankRegistry.KEY_TANKS_CLEARED)))
                    .build();

    public static final MultiblockRegistration<CoolingTowerLogic.State> COOLING_TOWER =
            stone(new CoolingTowerLogic(), "cooling_tower")
                    .structure(() -> CoolingTower.INSTANCE)
                    .component(new ClearTank<>(() -> CoolingTowerLogic.INPUT_FLUID_POIS, s -> { s.tanks.input0().drain(Integer.MAX_VALUE, FluidAction.EXECUTE); s.tanks.input1().drain(Integer.MAX_VALUE, FluidAction.EXECUTE); }, Component.translatable(ClearTankRegistry.KEY_TANKS_CLEARED)))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<DistillerLogic.State> DISTILLER =
            metal(new DistillerLogic(), "distiller")
                    .structure(() -> Distiller.INSTANCE)
                    .redstone(s -> s.rsState, () -> DistillerLogic.REDSTONE_POI)
                    .component(new ClearTank<>(() -> DistillerLogic.INPUT_FLUID_POIS, s -> s.tanks.input().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .component(new MultiblockGui<>(MenuTypes.DISTILLER_MENU))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<ElectrolyticCrucibleBatteryLogic.State> ELECTROLYTIC_CRUCIBLE_BATTERY =
            metal(new ElectrolyticCrucibleBatteryLogic(), "electrolytic_crucible_battery")
                    .structure(() -> ElectrolyticCrucibleBattery.INSTANCE)
                    .redstoneAware()
                    .component(new ClearTank<>(() -> ElectrolyticCrucibleBatteryLogic.INPUT_FLUID_POIS, s -> s.tanks.input().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<GasTurbineLogic.State> GAS_TURBINE =
            metal(new GasTurbineLogic(), "gas_turbine")
                    .structure(() -> GasTurbine.INSTANCE)
                    .redstone(s -> s.rsState, () -> GasTurbineLogic.REDSTONE_POI)
                    .component(new ClearTank<>(() -> GasTurbineLogic.INPUT_FLUID_POIS, s -> s.tank.drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<HeatExchangerLogic.State> HEAT_EXCHANGER =
            metal(new HeatExchangerLogic(), "heat_exchanger")
                    .structure(() -> HeatExchanger.INSTANCE)
                    .redstone(s -> s.rsState, () -> HeatExchangerLogic.REDSTONE_POI)
                    .component(new ClearTank<>(() -> HeatExchangerLogic.INPUT_FLUID_POIS, s -> { s.tanks.input0().drain(Integer.MAX_VALUE, FluidAction.EXECUTE); s.tanks.input1().drain(Integer.MAX_VALUE, FluidAction.EXECUTE); }, Component.translatable(ClearTankRegistry.KEY_TANKS_CLEARED)))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<MeltingCrucibleLogic.State> MELTING_CRUCIBLE =
            metal(new MeltingCrucibleLogic(), "melting_crucible")
                    .structure(() -> MeltingCrucible.INSTANCE)
                    .redstone(s -> s.rsState, () -> MeltingCrucibleLogic.REDSTONE_POI)
                    .component(new ClearTank<>(() -> MeltingCrucibleLogic.INPUT_FLUID_POIS, s -> s.tanks.input().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .component(new MultiblockGui<>(MenuTypes.MELTING_CRUCIBLE_MENU))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<RadiatorLogic.State> RADIATOR =
            metalNoMirror(new RadiatorLogic(), "radiator")
                    .structure(() -> Radiator.INSTANCE)
                    .redstoneAware()
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<RadiatorHorizontalLogic.State> RADIATOR_HORIZONTAL =
            metalNoMirror(new RadiatorHorizontalLogic(), "radiator_horizontal")
                    .structure(() -> RadiatorHorizontal.INSTANCE)
                    .redstoneAware()
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<SolarCollectorLogic.State> SOLAR_COLLECTOR =
            metalNoMirror(new SolarCollectorLogic(), "solar_collector")
                    .structure(() -> SolarCollector.INSTANCE)
                    .build();

    public static final MultiblockRegistration<SolarMelterLogic.State> SOLAR_MELTER =
            metal(new SolarMelterLogic(), "solar_melter")
                    .structure(() -> SolarMelter.INSTANCE)
                    .redstoneAware()
                    .component(new ClearTank<>(() -> SolarMelterLogic.INPUT_FLUID_POIS, s -> s.tanks.input().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .component(new MultiblockGui<>(MenuTypes.SOLAR_MELTER_MENU))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<SolarReflectorLogic.State> SOLAR_REFLECTOR =
            metalNoMirror(new SolarReflectorLogic(), "solar_reflector")
                    .structure(() -> SolarReflector.INSTANCE)
                    .build();

    public static final MultiblockRegistration<SolarTowerLogic.State> SOLAR_TOWER =
            metal(new SolarTowerLogic(), "solar_tower")
                    .structure(() -> SolarTower.INSTANCE)
                    .redstone(s -> s.rsState, () -> SolarTowerLogic.REDSTONE_POI)
                    .component(new ClearTank<>(() -> SolarTowerLogic.INPUT_FLUID_POIS, s -> s.tanks.input().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .component(new MultiblockGui<>(MenuTypes.SOLAR_TOWER_MENU))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<SteamTurbineLogic.State> STEAM_TURBINE =
            metal(new SteamTurbineLogic(), "steam_turbine")
                    .structure(() -> SteamTurbine.INSTANCE)
                    .redstone(s -> s.rsState, () -> SteamTurbineLogic.REDSTONE_POI)
                    .component(new ClearTank<>(() -> SteamTurbineLogic.INPUT_FLUID_POIS, s -> s.tanks.input().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<SteelSheetmetalTankLogic.State> STEEL_SHEETMETAL_TANK =
            metal(new SteelSheetmetalTankLogic(), "steel_sheetmetal_tank")
                    .structure(() -> SteelSheetmetalTank.INSTANCE)
                    .withComparator()
                    .build();

    public static final MultiblockRegistration<StyleNOXLogic.State> STYLENOX =
            metal(new StyleNOXLogic(), "stylenox")
                    .structure(() -> StyleNOX.INSTANCE)
                    .redstone(s -> s.rsState, () -> StyleNOXLogic.REDSTONE_POI)
                    .component(new ClearTank<>(() -> StyleNOXLogic.WATER_INPUT_POS_LIST, s -> s.tanks.water().drain(Integer.MAX_VALUE, FluidAction.EXECUTE), Component.translatable(ClearTankRegistry.KEY_TANK_CLEARED)))
                    .component(new MultiblockGui<>(MenuTypes.STYLENOX_MENU))
                    .withComparator()
                    .build();

    @SuppressWarnings("unused") public static List<Class<? extends Block>> getAllBlockClasses() {
        return List.of(
                ADVANCED_COKE_OVEN.block().get().getClass(),
                ALTERNATOR.block().get().getClass(),
                BOILER_LIQUID.block().get().getClass(),
                BOILER_SOLID.block().get().getClass(),
                BOILER_TANK.block().get().getClass(),
                CO2_COLLECTOR.block().get().getClass(),
                COOLING_TOWER.block().get().getClass(),
                DISTILLER.block().get().getClass(),
                ELECTROLYTIC_CRUCIBLE_BATTERY.block().get().getClass(),
                GAS_TURBINE.block().get().getClass(),
                HEAT_EXCHANGER.block().get().getClass(),
                MELTING_CRUCIBLE.block().get().getClass(),
                RADIATOR.block().get().getClass(),
                RADIATOR_HORIZONTAL.block().get().getClass(),
                SOLAR_COLLECTOR.block().get().getClass(),
                SOLAR_MELTER.block().get().getClass(),
                SOLAR_REFLECTOR.block().get().getClass(),
                SOLAR_TOWER.block().get().getClass(),
                STEAM_TURBINE.block().get().getClass(),
                STEEL_SHEETMETAL_TANK.block().get().getClass(),
                STYLENOX.block().get().getClass()
        );
    }

    public static void init() {
        if (INITIALIZED) { return; }
        INITIALIZED = true;

        registerMB("advanced_coke_oven", AdvancedCokeOven.INSTANCE, ADVANCED_COKE_OVEN);
        registerMB("alternator", Alternator.INSTANCE, ALTERNATOR);
        registerMB("boiler_liquid", BoilerLiquid.INSTANCE, BOILER_LIQUID);
        registerMB("boiler_solid", BoilerSolid.INSTANCE, BOILER_SOLID);
        registerMB("boiler_tank", BoilerTank.INSTANCE, BOILER_TANK);
        registerMB("co2_collector", Co2Collector.INSTANCE, CO2_COLLECTOR);
        registerMB("cooling_tower", CoolingTower.INSTANCE, COOLING_TOWER);
        registerMB("distiller", Distiller.INSTANCE, DISTILLER);
        registerMB("electrolytic_crucible_battery", ElectrolyticCrucibleBattery.INSTANCE, ELECTROLYTIC_CRUCIBLE_BATTERY);
        registerMB("gas_turbine", GasTurbine.INSTANCE, GAS_TURBINE);
        registerMB("heat_exchanger", HeatExchanger.INSTANCE, HEAT_EXCHANGER);
        registerMB("melting_crucible", MeltingCrucible.INSTANCE, MELTING_CRUCIBLE);
        registerMB("radiator", Radiator.INSTANCE, RADIATOR);
        registerMB("radiator_horizontal", RadiatorHorizontal.INSTANCE, RADIATOR_HORIZONTAL);
        registerMB("solar_collector", SolarCollector.INSTANCE, SOLAR_COLLECTOR);
        registerMB("solar_melter", SolarMelter.INSTANCE, SOLAR_MELTER);
        registerMB("solar_reflector", SolarReflector.INSTANCE, SOLAR_REFLECTOR);
        registerMB("solar_tower", SolarTower.INSTANCE, SOLAR_TOWER);
        registerMB("steam_turbine", SteamTurbine.INSTANCE, STEAM_TURBINE);
        registerMB("steel_sheetmetal_tank", SteelSheetmetalTank.INSTANCE, STEEL_SHEETMETAL_TANK);
        registerMB("stylenox", StyleNOX.INSTANCE, STYLENOX);
    }

    public static void forceClassLoad() { init(); }
}
