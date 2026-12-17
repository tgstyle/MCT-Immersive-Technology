package mctmods.immersivetechnology.core.registration;

import mctmods.immersivetechnology.common.recipes.AdvancedCokeOvenRecipe;
import mctmods.immersivetechnology.common.recipes.BoilerLiquidRecipe;
import mctmods.immersivetechnology.common.recipes.BoilerSolidRecipe;
import mctmods.immersivetechnology.common.recipes.BoilerTankRecipe;
import mctmods.immersivetechnology.common.recipes.CoolingTowerRecipe;
import mctmods.immersivetechnology.common.recipes.DistillerRecipe;
import mctmods.immersivetechnology.common.recipes.ElectrolyticCrucibleBatteryRecipe;
import mctmods.immersivetechnology.common.recipes.GasTurbineRecipe;
import mctmods.immersivetechnology.common.recipes.HeatExchangerRecipe;
import mctmods.immersivetechnology.common.recipes.MeltingCrucibleRecipe;
import mctmods.immersivetechnology.common.recipes.RadiatorRecipe;
import mctmods.immersivetechnology.common.recipes.SolarTowerRecipe;
import mctmods.immersivetechnology.common.recipes.SteamTurbineRecipe;
import mctmods.immersivetechnology.common.recipes.StyleNOXRecipe;
import mctmods.immersivetechnology.common.recipes.serializer.AdvancedCokeOvenRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.BoilerLiquidRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.BoilerSolidRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.BoilerTankRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.CoolingTowerRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.DistillerRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.ElectrolyticCrucibleBatteryRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.GasTurbineRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.HeatExchangerRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.MeltingCrucibleRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.RadiatorRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.SolarTowerRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.SteamTurbineRecipeSerializer;
import mctmods.immersivetechnology.common.recipes.serializer.StyleNOXRecipeSerializer;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.crafting.ICRecipeType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RecipeTypes {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, Reference.MODID);
    private static final DeferredRegister<RecipeType<?>> REGISTER = DeferredRegister.create(Registries.RECIPE_TYPE, Reference.MODID);
    public static final ICRecipeType<AdvancedCokeOvenRecipe> ADVANCED_COKE_OVEN = register("advanced_coke_oven", AdvancedCokeOvenRecipe.class);
    public static final ICRecipeType<BoilerLiquidRecipe> BOILER_LIQUID = register("boiler_liquid", BoilerLiquidRecipe.class);
    public static final ICRecipeType<BoilerSolidRecipe> BOILER_SOLID = register("boiler_solid", BoilerSolidRecipe.class);
    public static final ICRecipeType<BoilerTankRecipe> BOILER_TANK = register("boiler_tank", BoilerTankRecipe.class);
    public static final ICRecipeType<CoolingTowerRecipe> COOLING_TOWER = register("cooling_tower", CoolingTowerRecipe.class);
    public static final ICRecipeType<DistillerRecipe> DISTILLER = register("distiller", DistillerRecipe.class);
    public static final ICRecipeType<ElectrolyticCrucibleBatteryRecipe> ELECTROLYTIC_CRUCIBLE_BATTERY = register("electrolytic_crucible_battery", ElectrolyticCrucibleBatteryRecipe.class);
    public static final ICRecipeType<GasTurbineRecipe> GAS_TURBINE = register("gas_turbine", GasTurbineRecipe.class);
    public static final ICRecipeType<HeatExchangerRecipe> HEAT_EXCHANGER = register("heat_exchanger", HeatExchangerRecipe.class);
    public static final ICRecipeType<MeltingCrucibleRecipe> MELTING = register("melting", MeltingCrucibleRecipe.class);
    public static final ICRecipeType<RadiatorRecipe> RADIATOR = register("radiator", RadiatorRecipe.class);
    public static final ICRecipeType<SolarTowerRecipe> SOLAR_TOWER = register("solar_tower", SolarTowerRecipe.class);
    public static final ICRecipeType<SteamTurbineRecipe> STEAM_TURBINE = register("steam_turbine", SteamTurbineRecipe.class);
    public static final ICRecipeType<StyleNOXRecipe> STYLENOX = register("stylenox", StyleNOXRecipe.class);

    static {
        AdvancedCokeOvenRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("advanced_coke_oven", AdvancedCokeOvenRecipeSerializer::new);
        BoilerLiquidRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("boiler_liquid", BoilerLiquidRecipeSerializer::new);
        BoilerSolidRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("boiler_solid", BoilerSolidRecipeSerializer::new);
        BoilerTankRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("boiler_tank", BoilerTankRecipeSerializer::new);
        CoolingTowerRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("cooling_tower", CoolingTowerRecipeSerializer::new);
        DistillerRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("distiller", DistillerRecipeSerializer::new);
        ElectrolyticCrucibleBatteryRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("electrolytic_crucible_battery", ElectrolyticCrucibleBatteryRecipeSerializer::new);
        GasTurbineRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("gas_turbine", GasTurbineRecipeSerializer::new);
        HeatExchangerRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("heat_exchanger", HeatExchangerRecipeSerializer::new);
        MeltingCrucibleRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("melting", MeltingCrucibleRecipeSerializer::new);
        RadiatorRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("radiator", RadiatorRecipeSerializer::new);
        SolarTowerRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("solar_tower", SolarTowerRecipeSerializer::new);
        SteamTurbineRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("steam_turbine", SteamTurbineRecipeSerializer::new);
        StyleNOXRecipe.SERIALIZER = RECIPE_SERIALIZERS.register("stylenox", StyleNOXRecipeSerializer::new);
    }

    private static <T extends Recipe<?>> ICRecipeType<T> register(String name, Class<T> type) { return ICRecipeType.register(REGISTER, name, type); }

    public static void init(net.neoforged.bus.api.IEventBus modEventBus) {
        REGISTER.register(modEventBus);
        RECIPE_SERIALIZERS.register(modEventBus);
    }
}
