package mctmods.immersivetechnology.core.proxy;

import mctmods.immersivetechnology.client.gui.*;
import mctmods.immersivetechnology.client.gui.CrateScreen;
import mctmods.immersivetechnology.client.gui.FluidValveScreen;
import mctmods.immersivetechnology.client.gui.LoadControllerScreen;
import mctmods.immersivetechnology.client.gui.StackLimiterScreen;
import mctmods.immersivetechnology.client.models.multiblock.RotorModels;
import mctmods.immersivetechnology.client.models.multiblock.SolarCollectorModels;
import mctmods.immersivetechnology.client.models.multiblock.SolarReflectorModels;
import mctmods.immersivetechnology.client.models.multiblock.StyleNOXModels;
import mctmods.immersivetechnology.client.renderer.*;
import mctmods.immersivetechnology.client.renderer.AdvancedCokeOvenBaseheaterRenderer;
import mctmods.immersivetechnology.client.util.ClientUtils;
import mctmods.immersivetechnology.common.multiblocks.metal.Alternator;
import mctmods.immersivetechnology.common.multiblocks.metal.BoilerLiquid;
import mctmods.immersivetechnology.common.multiblocks.metal.BoilerSolid;
import mctmods.immersivetechnology.common.multiblocks.metal.BoilerTank;
import mctmods.immersivetechnology.common.multiblocks.metal.Co2Collector;
import mctmods.immersivetechnology.common.multiblocks.metal.Distiller;
import mctmods.immersivetechnology.common.multiblocks.metal.ElectrolyticCrucibleBattery;
import mctmods.immersivetechnology.common.multiblocks.metal.GasTurbine;
import mctmods.immersivetechnology.common.multiblocks.metal.HeatExchanger;
import mctmods.immersivetechnology.common.multiblocks.metal.MeltingCrucible;
import mctmods.immersivetechnology.common.multiblocks.metal.Radiator;
import mctmods.immersivetechnology.common.multiblocks.metal.RadiatorHorizontal;
import mctmods.immersivetechnology.common.multiblocks.metal.SolarCollector;
import mctmods.immersivetechnology.common.multiblocks.metal.SolarMelter;
import mctmods.immersivetechnology.common.multiblocks.metal.SolarReflector;
import mctmods.immersivetechnology.common.multiblocks.metal.SolarTower;
import mctmods.immersivetechnology.common.multiblocks.metal.SteamTurbine;
import mctmods.immersivetechnology.common.multiblocks.metal.SteelSheetmetalTank;
import mctmods.immersivetechnology.common.multiblocks.metal.StyleNOX;
import mctmods.immersivetechnology.common.multiblocks.metal.logic.SolarCollectorLogic;
import mctmods.immersivetechnology.common.multiblocks.metal.logic.SteelSheetmetalTankLogic;
import mctmods.immersivetechnology.common.multiblocks.stone.AdvancedCokeOven;
import mctmods.immersivetechnology.common.multiblocks.stone.CoolingTower;
import mctmods.immersivetechnology.core.config.ServerConfig;
import mctmods.immersivetechnology.core.lib.Reference;
import mctmods.immersivetechnology.core.registration.BlockEntities;
import mctmods.immersivetechnology.core.registration.MenuTypes;
import mctmods.immersivetechnology.core.registration.ModBlocks;
import mctmods.immersivetechnology.core.registration.ModFluids;
import mctmods.immersivetechnology.core.registration.ModItems;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.registration.Particles;
import mctmods.immersivetechnology.core.config.ClientConfig;

import com.immersiveconvergence.api.ICMods;
import com.immersiveconvergence.api.block.IFlagItem;
import com.immersiveconvergence.api.client.BaseBlockEntityRenderer;
import com.immersiveconvergence.api.client.StandaloneModel;
import com.immersiveconvergence.api.client.gui.BaseContainerScreen;
import com.immersiveconvergence.api.client.mirror.MirrorModelLoader;
import com.immersiveconvergence.api.client.split.SplitModelHandler;
import com.immersiveconvergence.api.fluid.FluidEntry;
import com.immersiveconvergence.api.fluid.ICPipes;
import com.immersiveconvergence.api.manual.ICManual;
import com.immersiveconvergence.api.manual.ICManualTokens;
import com.immersiveconvergence.api.multiblock.MachineTemplateMultiblock;
import com.immersiveconvergence.api.multiblock.TemplateMultiblock;
import com.immersiveconvergence.api.particles.CampfireSmokeProvider;
import com.immersiveconvergence.api.particles.ColoredSmokeProvider;
import com.immersiveconvergence.api.particles.SmokeCustomProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import com.immersiveconvergence.api.particles.ColoredSmoke;
import com.immersiveconvergence.api.particles.ParticleSettings;
import java.util.List;
import java.util.function.Supplier;

@EventBusSubscriber(modid = Reference.MODID, value = Dist.CLIENT) public class ClientProxy extends CommonProxy {
    private static final String CAT_IT = "it";
    private static final String CAT_POWER = "it_power";
    private static final String CAT_PROCESSING = "it_processing";
    private static final List<Vec3i> BASEHEATER_PARTS = List.of(new BlockPos(-1, 0, 0), BlockPos.ZERO, new BlockPos(1, 0, 0));

    @SubscribeEvent public static void onClientSetup(FMLClientSetupEvent event) {
        BaseBlockEntityRenderer.viewDistanceModifier = () -> ClientConfig.multiblockSpecialRenderDistanceModifier;
        ParticleSettings.particleCollide = () -> ClientConfig.particleCollide;
        ParticleSettings.coloredSmokeHeight = () -> ClientConfig.coloredSmokeHeight;
        ParticleSettings.customSmokeHeight = () -> ClientConfig.customSmokeHeight;
        ColoredSmoke.typeSupplier = Particles.COLORED_SMOKE::get;
        event.enqueueWork(() -> {
            FluidEntry.registerRenderLayers(ModFluids.ALL_ENTRIES);

            ICManualTokens.registerConfigGetter(Reference.MODID, key -> switch (key) {
                case "advanced_coke_oven.baseheater_energy_consumption" -> ServerConfig.advancedCokeOvenBaseheaterEnergyConsumption;
                case "alternator.alternator_energy_capacity" -> ServerConfig.alternatorEnergyCapacity;
                case "alternator.alternator_max_output" -> ServerConfig.alternatorMaxOutput;
                case "boiler_tank.tank_capacity" -> ServerConfig.boilerTankCapacity;
                case "co2_collector.co2_tank_capacity" -> ServerConfig.co2CollectorCo2TankCapacity;
                case "co2_collector.flue_tank_capacity" -> ServerConfig.co2CollectorFlueTankCapacity;
                case "distiller.energy_capacity" -> ServerConfig.distillerEnergyCapacity;
                case "electrolytic_crucible_battery.energy_capacity" -> ServerConfig.electrolyticCrucibleBatteryEnergyCapacity;
                case "heat_exchanger.energy_capacity" -> ServerConfig.heatExchangerEnergyCapacity;
                case "melting_crucible.energy_capacity" -> ServerConfig.meltingCrucibleEnergyCapacity;
                case "solar_collector.energy_per_section" -> SolarCollectorLogic.energyPerTick(1);
                case "solar_collector.energy_max" -> SolarCollectorLogic.energyPerTick(4);
                case "steel_sheetmetal_tank.capacity" -> ServerConfig.steelSheetmetalTankCapacity;
                case "steel_sheetmetal_tank.comparator_height" -> SteelSheetmetalTankLogic.COMPARATOR_HEIGHT;
                case "stylenox.energy_capacity" -> ServerConfig.stylenoxEnergyCapacity;
                case "stylenox.startup_time" -> ServerConfig.stylenoxStartupTime;
                case "fluid_pipe.pressurized" -> ICPipes.getTransferableAmount(true);
                case "fluid_pipe.unpressurized" -> ICPipes.getTransferableAmount(false);
                default -> null;
            });
            registerManualEntries();
        });
    }

    private static void registerManualEntries() {
        ICManual.addEntry("intro", CAT_IT, ICManual.text("intro0"));
        ICManual.addEntry("fluidPipes", CAT_IT, ICManual.text("fluidPipes0"), ICManual.text("fluidPipes1"));
        ICManual.addEntry("technologistsWrench", CAT_IT, ICManual.crafting("technologistsWrench0", new ItemStack(ModItems.FORMATION_TOOL.get())));
        ICManual.addEntry("advancedCokeOven", CAT_PROCESSING, ICManual.multiblock("advancedCokeOven0", AdvancedCokeOven.INSTANCE), ICManual.text("advancedCokeOven1"), ICManual.crafting("advancedCokeOven2", new ItemStack(ModBlocks.Metal.ADVANCED_COKE_OVEN_BASEHEATER.get())), ICManual.text("advancedCokeOven3"));
        ICManual.addEntry("boilerTank", CAT_POWER, ICManual.multiblock("boilerTank0", BoilerTank.INSTANCE), ICManual.text("boilerTank1"), ICManual.text("boilerTank2"));
        ICManual.addEntry("boilerLiquid", CAT_POWER, ICManual.multiblock("boilerLiquid0", BoilerLiquid.INSTANCE), ICManual.text("boilerLiquid1"), ICManual.text("boilerLiquid2"));
        ICManual.addEntry("boilerSolid", CAT_POWER, ICManual.multiblock("boilerSolid0", BoilerSolid.INSTANCE), ICManual.text("boilerSolid1"), ICManual.text("boilerSolid2"));
        ICManual.addEntry("solarTower", CAT_POWER, ICManual.multiblock("solarTower0", SolarTower.INSTANCE), ICManual.text("solarTower1"), ICManual.text("solarTower2"));
        ICManual.addEntry("solarReflector", CAT_POWER, ICManual.multiblock("solarReflector0", SolarReflector.INSTANCE), ICManual.text("solarReflector1"), ICManual.text("solarReflector2"), ICManual.text("solarReflector3"));
        ICManual.addEntry("solarCollector", CAT_POWER, ICManual.multiblock("solarCollector0", SolarCollector.INSTANCE), ICManual.text("solarCollector1"));
        ICManual.addEntry("heatExchanger", CAT_POWER, ICManual.multiblock("heatExchanger0", HeatExchanger.INSTANCE), ICManual.text("heatExchanger1"), ICManual.text("heatExchanger2"));
        ICManual.addEntry("alternator", CAT_POWER, ICManual.multiblock("alternator0", Alternator.INSTANCE), ICManual.text("alternator1"), ICManual.image("alternator2", "immersivetechnology:textures/misc/alternator.png;0;0;110;50"));
        ICManual.addEntry("steamTurbine", CAT_POWER, ICManual.multiblock("steamTurbine0", SteamTurbine.INSTANCE), ICManual.text("steamTurbine1"), ICManual.text("steamTurbine2"), ICManual.text("steamTurbine3"));
        ICManual.addEntry("gasTurbine", CAT_POWER, ICManual.multiblock("gasTurbine0", GasTurbine.INSTANCE), ICManual.text("gasTurbine1"), ICManual.text("gasTurbine2"), ICManual.text("gasTurbine3"), ICManual.text("gasTurbine4"));
        ICManual.addEntry("co2Collector", CAT_POWER, ICManual.multiblock("co2Collector0", Co2Collector.INSTANCE), ICManual.text("co2Collector1"), ICManual.text("co2Collector2"), ICManual.text("co2Collector3"));
        ICManual.addEntry("stylenox", CAT_POWER, ICManual.multiblock("stylenox0", StyleNOX.INSTANCE), ICManual.text("stylenox1"), ICManual.text("stylenox2"));
        ICManual.addEntry("coolingTower", CAT_POWER, ICManual.multiblock("coolingTower0", CoolingTower.INSTANCE), ICManual.text("coolingTower1"), ICManual.text("coolingTower2"));
        ICManual.addEntry("radiator", CAT_POWER, ICManual.multiblock("radiator0", Radiator.INSTANCE), ICManual.text("radiator1"), ICManual.text("radiator2"), ICManual.multiblock("radiator3", RadiatorHorizontal.INSTANCE));
        if (ICMods.ieContent()) { ICManual.addEntry("valves", CAT_IT, ICManual.crafting("valves0", new ItemStack(ModBlocks.Metal.VALVE_LIMITER.get())), ICManual.text("valves1"), ICManual.crafting("valves2", new ItemStack(ModBlocks.Metal.VALVE_LOAD.get())), ICManual.text("valves3"), ICManual.crafting("valves4", new ItemStack(ModBlocks.Metal.VALVE_FLUID.get())), ICManual.text("valves5")); }
        ICManual.addEntry("steelTank", CAT_PROCESSING, ICManual.multiblock("steelTank0", SteelSheetmetalTank.INSTANCE), ICManual.text("steelTank1"), ICManual.text("steelTank2"));
        ICManual.addEntry("distiller", CAT_PROCESSING, ICManual.multiblock("distiller0", Distiller.INSTANCE), ICManual.text("distiller1"), ICManual.text("distiller2"));
        ICManual.addEntry("meltingCrucible", CAT_PROCESSING, ICManual.multiblock("meltingCrucible0", MeltingCrucible.INSTANCE), ICManual.text("meltingCrucible1"), ICManual.text("meltingCrucible2"));
        ICManual.addEntry("solarMelter", CAT_PROCESSING, ICManual.multiblock("solarMelter0", SolarMelter.INSTANCE), ICManual.text("solarMelter1"), ICManual.text("solarMelter2"), ICManual.text("solarMelter3"));
        ICManual.addEntry("electrolyticCrucibleBattery", CAT_PROCESSING, ICManual.multiblock("electrolyticCrucibleBattery0", ElectrolyticCrucibleBattery.INSTANCE), ICManual.text("electrolyticCrucibleBattery1"), ICManual.text("electrolyticCrucibleBattery2"), ICManual.text("electrolyticCrucibleBattery3"));
    }

    @SubscribeEvent public static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(MenuTypes.ADVANCED_COKE_OVEN_MENU.getType(), AdvancedCokeOvenScreen::new);
        event.register(MenuTypes.BOILER_LIQUID_MENU.getType(), BoilerLiquidScreen::new);
        event.register(MenuTypes.BOILER_SOLID_MENU.getType(), BoilerSolidScreen::new);
        event.register(MenuTypes.BOILER_TANK_MENU.getType(), BoilerTankScreen::new);
        event.register(MenuTypes.CRATE_CREATIVE.getType(), CrateScreen::new);
        event.register(MenuTypes.DISTILLER_MENU.getType(), DistillerScreen::new);
        event.register(MenuTypes.MELTING_CRUCIBLE_MENU.getType(), MeltingCrucibleScreen::new);
        event.register(MenuTypes.SOLAR_MELTER_MENU.getType(), SolarScreen::new);
        event.register(MenuTypes.SOLAR_TOWER_MENU.getType(), SolarScreen::new);
        event.register(MenuTypes.STYLENOX_MENU.getType(), StyleNOXScreen::new);
        event.register(MenuTypes.TRASH_ITEM.getType(), TrashItemScreen::new);
        if (ICMods.ieContent()) {
            event.register(MenuTypes.VALVE_FLUID.getType(), FluidValveScreen::new);
            event.register(MenuTypes.VALVE_LIMITER.getType(), StackLimiterScreen::new);
            event.register(MenuTypes.VALVE_LOAD.getType(), LoadControllerScreen::new);
        }
    }

    @SubscribeEvent public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(Particles.COLORED_SMOKE.get(), ColoredSmokeProvider::new);
        event.registerSpriteSet(Particles.SMOKE_CUSTOM.get(), SmokeCustomProvider::new);
        event.registerSpriteSet(Particles.CAMPFIRE_SMOKE.get(), CampfireSmokeProvider::new);
    }

    @SubscribeEvent public static void onItemColor(RegisterColorHandlersEvent.Item event) {
        for (Supplier<? extends Item> holder : ModItems.getItemRegistryMap().values()) {
            Item i = holder.get();
            if (i instanceof IFlagItem) {
                event.register((stack, tintIndex) -> {
                    if (stack.getItem() instanceof IFlagItem type) { return type.getColor(tintIndex); }
                    return 0xffffff;
                }, i);
            }
        }
        FluidEntry.registerItemColors(event, ModFluids.ALL_ENTRIES);
    }

    @SubscribeEvent public static void onBlockColor(RegisterColorHandlersEvent.Block event) { FluidEntry.registerBlockColors(event, ModFluids.ALL_ENTRIES); }

    @Override public void reinitializeGUI() {
        Screen currentScreen = Minecraft.getInstance().screen;
        if (currentScreen instanceof BaseContainerScreen) { currentScreen.init(Minecraft.getInstance(), currentScreen.width, currentScreen.height); }
    }

    @Override public Level getClientWorld() { return Minecraft.getInstance().level; }

    @Override public Player getClientPlayer() { return Minecraft.getInstance().player; }

    @Override public boolean isShiftDown() { return Screen.hasShiftDown(); }

    @Override public void addChatMessage(Component message) { Minecraft.getInstance().gui.getChat().addMessage(message); }

    @Override public boolean particlesVisible(Vec3 pos) { return ClientUtils.particlesVisible(pos); }

    @Override public float attenuated(Vec3 pos, double falloff, float volume) { return ClientUtils.attenuated(pos, falloff, volume); }

    @Override public float linearFalloff(Vec3 pos, double range) { return ClientUtils.linearFalloff(pos, range); }

    @Override public void exhaust(Level level, BlockPos pos, Direction facing, float normSpeed, FluidStack fluid) { ClientUtils.exhaust(level, pos, facing, normSpeed, fluid); }

    @Override public void exhaust(Level level, Vec3 smokePos, Direction facing, float normSpeed, FluidStack fluid, double speedScale, float sizeScale) { ClientUtils.exhaust(level, smokePos, facing, normSpeed, fluid, speedScale, sizeScale); }

    @Override public void boilerExhaust(Level level, BlockPos exhaust, boolean smoking) { ClientUtils.boilerExhaust(level, exhaust, smoking); }

    @SubscribeEvent public static void registerModelLoaders(ModelEvent.RegisterGeometryLoaders ev) {
        ev.register(Reference.rl("mirror"), MirrorModelLoader.INSTANCE);
        RotorModels.ROTOR = new StandaloneModel(Reference.rl("dynamic/rotor"));
        RotorModels.ROTOR_EAST_WEST = new StandaloneModel(Reference.rl("dynamic/rotor_east_west"));
        RotorModels.GAS_TURBINE_FAN = new StandaloneModel(Reference.rl("dynamic/gas_turbine_fan"));
        SolarCollectorModels.SUPPORT = new StandaloneModel(Reference.rl("dynamic/solar_collector_support"));
        SolarCollectorModels.PANEL = new StandaloneModel(Reference.rl("dynamic/solar_collector_panel"));
        SolarReflectorModels.SUPPORT = new StandaloneModel(Reference.rl("dynamic/solar_reflector_support"));
        SolarReflectorModels.MIRROR = new StandaloneModel(Reference.rl("dynamic/solar_reflector_mirror"));
        AdvancedCokeOvenBaseheaterRenderer.FAN_MODEL = new StandaloneModel(Reference.rl("dynamic/advanced_coke_oven_baseheater_fan"));
        StyleNOXModels.RODS = new StandaloneModel(Reference.rl("dynamic/stylenox_rods"));
        registerSplitModels();
    }

    private static void registerSplitModels() {
        for (TemplateMultiblock template : MultiblockRegistry.MB_TEMPLATE_MAP.values()) {
            if (template instanceof MachineTemplateMultiblock multiblock) { SplitModelHandler.register(multiblock.getBlock(), multiblock.getUniqueName()); }
        }
        SplitModelHandler.register(ModBlocks.Metal.ADVANCED_COKE_OVEN_BASEHEATER.get(), BASEHEATER_PARTS, Direction.SOUTH);
    }

    @SubscribeEvent public static void registerRenders(EntityRenderersEvent.RegisterRenderers event) { registerBERenders(event); }

    private static <T extends BlockEntity> void registerBERender(EntityRenderersEvent.RegisterRenderers event, Supplier<BlockEntityType<? extends T>> type, BlockEntityRendererProvider<T> provider) { event.registerBlockEntityRenderer(type.get(), provider); }

    public static void registerBERenders(EntityRenderersEvent.RegisterRenderers event) {
        registerBERender(event, BlockEntities.ADVANCED_COKE_OVEN_BASEHEATER::get, ctx -> new AdvancedCokeOvenBaseheaterRenderer());
        registerBERender(event, MultiblockRegistry.STEAM_TURBINE.masterBE(), ctx2 -> new SteamTurbineRenderer());
        registerBERender(event, MultiblockRegistry.GAS_TURBINE.masterBE(), ctx -> new GasTurbineRenderer());
        registerBERender(event, MultiblockRegistry.SOLAR_COLLECTOR.masterBE(), ctx -> new SolarCollectorRenderer());
        registerBERender(event, MultiblockRegistry.SOLAR_REFLECTOR.masterBE(), ctx1 -> new SolarReflectorRenderer());
        registerBERender(event, MultiblockRegistry.SOLAR_MELTER.masterBE(), ctx -> new SolarMelterRenderer());
        registerBERender(event, MultiblockRegistry.STEEL_SHEETMETAL_TANK.masterBE(), ctx -> new SteelSheetmetalTankRenderer());
        registerBERender(event, MultiblockRegistry.STYLENOX.masterBE(), ctx -> new StyleNOXRenderer());
    }
}
