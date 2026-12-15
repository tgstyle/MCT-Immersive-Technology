package mctmods.immersivetechnology.client.integration.jei;

import mctmods.immersivetechnology.client.gui.GuiAdvancedCokeOven;
import mctmods.immersivetechnology.client.integration.jei.boiler.BoilerLiquidRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.boiler.BoilerSolidRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.boiler.BoilerTankRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.coolingtower.CoolingTowerRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.distiller.DistillerRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.electrolyticcruciblebattery.ElectrolyticCrucibleBatteryRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.gasturbine.GasTurbineRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.heatexchanger.HeatExchangerRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.highpressuresteamturbine.HighPressureSteamTurbineRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.meltingcrucible.MeltingCrucibleRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.radiator.RadiatorRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.solartower.SolarTowerRecipeCategory;
import mctmods.immersivetechnology.client.integration.jei.steamturbine.SteamTurbineRecipeCategory;
import mctmods.immersivetechnology.common.recipes.BoilerLiquidRecipe;
import mctmods.immersivetechnology.common.recipes.BoilerSolidRecipe;
import mctmods.immersivetechnology.common.recipes.BoilerTankRecipe;
import mctmods.immersivetechnology.common.recipes.CoolingTowerRecipe;
import mctmods.immersivetechnology.common.recipes.DistillerRecipe;
import mctmods.immersivetechnology.common.recipes.ElectrolyticCrucibleBatteryRecipe;
import mctmods.immersivetechnology.common.recipes.GasTurbineRecipe;
import mctmods.immersivetechnology.common.recipes.HeatExchangerRecipe;
import mctmods.immersivetechnology.common.recipes.HighPressureSteamTurbineRecipe;
import mctmods.immersivetechnology.common.recipes.MeltingCrucibleRecipe;
import mctmods.immersivetechnology.common.recipes.RadiatorRecipe;
import mctmods.immersivetechnology.common.recipes.SolarTowerRecipe;
import mctmods.immersivetechnology.common.recipes.SteamTurbineRecipe;
import mctmods.immersivetechnology.core.config.Config.ITConfig.*;
import mctmods.immersivetechnology.core.integration.ITCompatModule;

import com.immersiveconvergence.api.ICIntegration;
import com.immersiveconvergence.api.ICMods;
import com.immersiveconvergence.client.integration.jei.ICFluidTooltipCallback;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraftforge.fluids.FluidStack;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;

@JEIPlugin public class JEIHelper implements IModPlugin {
    public static IJeiHelpers jeiHelpers;
    public static IModRegistry modRegistry;
    public static IDrawable slotDrawable;
    public static ITooltipCallback<FluidStack> fluidTooltipCallback = new ICFluidTooltipCallback();
    @SuppressWarnings("rawtypes") Map<Class, ITRecipeCategory> categories = new LinkedHashMap<>();

    @Override public void registerCategories(@Nonnull IRecipeCategoryRegistration registry) {
        jeiHelpers = registry.getJeiHelpers();
        IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        slotDrawable = guiHelper.getSlotDrawable();
        if (Multiblocks.enable.enable_distiller) { categories.put(DistillerRecipe.class, new DistillerRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_boiler) {
            categories.put(BoilerTankRecipe.class, new BoilerTankRecipeCategory(guiHelper));
            categories.put(BoilerLiquidRecipe.class, new BoilerLiquidRecipeCategory(guiHelper));
        }
        if (Multiblocks.enable.enable_boilerSolid) { categories.put(BoilerSolidRecipe.class, new BoilerSolidRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_solarTower) { categories.put(SolarTowerRecipe.class, new SolarTowerRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_steamTurbine) { categories.put(SteamTurbineRecipe.class, new SteamTurbineRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_coolingTower) { categories.put(CoolingTowerRecipe.class, new CoolingTowerRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_gasTurbine) { categories.put(GasTurbineRecipe.class, new GasTurbineRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_heatExchanger) { categories.put(HeatExchangerRecipe.class, new HeatExchangerRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_highPressureSteamTurbine) { categories.put(HighPressureSteamTurbineRecipe.class, new HighPressureSteamTurbineRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_electrolyticCrucibleBattery) { categories.put(ElectrolyticCrucibleBatteryRecipe.class, new ElectrolyticCrucibleBatteryRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_meltingCrucible || Multiblocks.enable.enable_solarMelter) { categories.put(MeltingCrucibleRecipe.class, new MeltingCrucibleRecipeCategory(guiHelper)); }
        if (Multiblocks.enable.enable_radiator) { categories.put(RadiatorRecipe.class, new RadiatorRecipeCategory(guiHelper)); }
        registry.addRecipeCategories(categories.values().toArray(new IRecipeCategory<?>[0]));
    }

    @SuppressWarnings("unchecked") @Override public void register(@Nonnull IModRegistry registryIn) {
        modRegistry = registryIn;
        for (ITRecipeCategory<Object, IRecipeWrapper> cat : categories.values()) {
            cat.addCatalysts(registryIn);
            modRegistry.handleRecipes(cat.getRecipeClass(), cat, cat.getRecipeCategoryUid());
        }
        if (Multiblocks.enable.enable_distiller) { modRegistry.addRecipes(new ArrayList<Object>((DistillerRecipe.recipeList)), "it.distiller"); }
        if (Multiblocks.enable.enable_boiler) {
            modRegistry.addRecipes(new ArrayList<Object>((BoilerTankRecipe.recipeList)), "it.boilerTank");
            modRegistry.addRecipes(new ArrayList<Object>((BoilerLiquidRecipe.fuelList)), "it.boilerLiquid");
        }
        if (Multiblocks.enable.enable_boilerSolid) { modRegistry.addRecipes(new ArrayList<Object>((BoilerSolidRecipe.fuelList)), "it.boilerSolid"); }
        if (Multiblocks.enable.enable_solarTower) { modRegistry.addRecipes(new ArrayList<Object>((SolarTowerRecipe.recipeList)), "it.solarTower"); }
        if (Multiblocks.enable.enable_steamTurbine) { modRegistry.addRecipes(new ArrayList<Object>((SteamTurbineRecipe.recipeList)), "it.steamTurbine"); }
        if (Multiblocks.enable.enable_coolingTower) { modRegistry.addRecipes(new ArrayList<Object>((CoolingTowerRecipe.recipeList)), "it.coolingTower"); }
        if (Multiblocks.enable.enable_gasTurbine) { modRegistry.addRecipes(new ArrayList<Object>((GasTurbineRecipe.recipeList)), "it.gasTurbine"); }
        if (Multiblocks.enable.enable_heatExchanger) { modRegistry.addRecipes(new ArrayList<Object>((HeatExchangerRecipe.recipeList)), "it.heatExchanger"); }
        if (Multiblocks.enable.enable_highPressureSteamTurbine) { modRegistry.addRecipes(new ArrayList<Object>((HighPressureSteamTurbineRecipe.recipeList)), "it.highPressureSteamTurbine"); }
        if (Multiblocks.enable.enable_electrolyticCrucibleBattery) { modRegistry.addRecipes(new ArrayList<Object>((ElectrolyticCrucibleBatteryRecipe.recipeList)), "it.electrolyticCrucibleBattery"); }
        if (Multiblocks.enable.enable_meltingCrucible || Multiblocks.enable.enable_solarMelter) { modRegistry.addRecipes(new ArrayList<Object>((MeltingCrucibleRecipe.recipeList)), "it.meltingCrucible"); }
        if (Multiblocks.enable.enable_radiator) { modRegistry.addRecipes(new ArrayList<Object>((RadiatorRecipe.recipeList)), "it.radiator"); }
        if (Multiblocks.enable.enable_advancedCokeOven && ICMods.immersiveEngineering()) {
            modRegistry.addRecipeCatalyst(ICIntegration.cokeOven(), "ie.cokeoven");
            modRegistry.addRecipeCatalyst(ITMultiblockIngredients.ADVANCED_COKE_OVEN, "ie.cokeoven");
            modRegistry.addRecipeClickArea(GuiAdvancedCokeOven.class, 58, 36, 11, 13, "ie.cokeoven");
        }
    }

    @SuppressWarnings("deprecation") @Override public void onRuntimeAvailable(@Nonnull IJeiRuntime jeiRuntime) {
        final IRecipeRegistry registry = jeiRuntime.getRecipeRegistry();
        ITCompatModule.jeiAddFunc = recipe -> {
            ITRecipeCategory<Object, ?> factory = getFactory(recipe.getClass());
            if (factory != null) { registry.addRecipe(factory.getRecipeWrapper(recipe), factory.getUid()); }
        };
        ITCompatModule.jeiRemoveFunc = recipe -> {
            ITRecipeCategory<Object, ?> factory = getFactory(recipe.getClass());
            if (factory != null) { registry.removeRecipe(factory.getRecipeWrapper(recipe), factory.getUid()); }
        };
    }

    @SuppressWarnings("unchecked") private ITRecipeCategory<Object, ?> getFactory(Class<?> recipeClass) {
        ITRecipeCategory<Object, ?> factory = this.categories.get(recipeClass);
        if (factory == null && recipeClass != Object.class) { factory = getFactory(recipeClass.getSuperclass()); }
        return factory;
    }
}
