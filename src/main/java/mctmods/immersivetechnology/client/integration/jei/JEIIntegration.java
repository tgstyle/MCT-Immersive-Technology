package mctmods.immersivetechnology.client.integration.jei;

import mctmods.immersivetechnology.client.gui.*;
import mctmods.immersivetechnology.client.integration.jei.category.AdvancedCokeOvenCategory;
import mctmods.immersivetechnology.client.integration.jei.category.BoilerLiquidCategory;
import mctmods.immersivetechnology.client.integration.jei.category.BoilerSolidCategory;
import mctmods.immersivetechnology.client.integration.jei.category.BoilerTankCategory;
import mctmods.immersivetechnology.client.integration.jei.category.CoolingTowerCategory;
import mctmods.immersivetechnology.client.integration.jei.category.DistillerCategory;
import mctmods.immersivetechnology.client.integration.jei.category.ElectrolyticCrucibleBatteryCategory;
import mctmods.immersivetechnology.client.integration.jei.category.GasTurbineCategory;
import mctmods.immersivetechnology.client.integration.jei.category.HeatExchangerCategory;
import mctmods.immersivetechnology.client.integration.jei.category.MeltingCrucibleCategory;
import mctmods.immersivetechnology.client.integration.jei.category.RadiatorCategory;
import mctmods.immersivetechnology.client.integration.jei.category.SolarTowerCategory;
import mctmods.immersivetechnology.client.integration.jei.category.SteamTurbineCategory;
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
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.integration.jei.JeiGuiHandlers;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import javax.annotation.Nonnull;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fluids.IFluidTank;

@SuppressWarnings({"unused"}) @JeiPlugin public class JEIIntegration implements IModPlugin {

    private static final ResourceLocation ID = Reference.rl("main");
    private static IIngredientManager ingredientManager;

    @Override @Nonnull public ResourceLocation getPluginUid() { return ID; }

    @Override public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new AdvancedCokeOvenCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new BoilerLiquidCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new BoilerSolidCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new BoilerTankCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new CoolingTowerCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new DistillerCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new ElectrolyticCrucibleBatteryCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new GasTurbineCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new HeatExchangerCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new RadiatorCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new MeltingCrucibleCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new SolarTowerCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new SteamTurbineCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override public void registerRecipes(@Nonnull IRecipeRegistration registration) {
        registration.addRecipes(JEIRecipeTypes.ADVANCED_COKE_OVEN_CUSTOM, getAdvancedCokeOvenCustomRecipes());
        registration.addRecipes(JEIRecipeTypes.BOILER_LIQUID, getBoilerLiquidRecipes());
        registration.addRecipes(JEIRecipeTypes.BOILER_SOLID, getBoilerSolidRecipes());
        registration.addRecipes(JEIRecipeTypes.BOILER_TANK, getBoilerRecipes());
        registration.addRecipes(JEIRecipeTypes.COOLING_TOWER, getCoolingTowerRecipes());
        registration.addRecipes(JEIRecipeTypes.DISTILLER, getDistillerRecipes());
        registration.addRecipes(JEIRecipeTypes.ELECTROLYTIC_CRUCIBLE_BATTERY, getElectrolyticCrucibleBatteryRecipes());
        registration.addRecipes(JEIRecipeTypes.GAS_TURBINE, getGasTurbineRecipes());
        registration.addRecipes(JEIRecipeTypes.HEAT_EXCHANGER, getHeatExchangerRecipes());
        registration.addRecipes(JEIRecipeTypes.RADIATOR, getRadiatorRecipes());
        registration.addRecipes(JEIRecipeTypes.MELTING, getSolarMelterRecipes());
        registration.addRecipes(JEIRecipeTypes.SOLAR_TOWER, getSolarTowerRecipes());
        registration.addRecipes(JEIRecipeTypes.STEAM_TURBINE, getSteamTurbineRecipes());
    }

    @Override public void registerRecipeCatalysts(@Nonnull IRecipeCatalystRegistration registration) {
        for (RecipeType<?> type : JEIRecipeTypes.advancedCokeOvenTypes()) { registration.addRecipeCatalyst(MultiblockRegistry.ADVANCED_COKE_OVEN.iconStack(), type); }
        registration.addRecipeCatalyst(MultiblockRegistry.BOILER_LIQUID.iconStack(), JEIRecipeTypes.BOILER_LIQUID);
        registration.addRecipeCatalyst(MultiblockRegistry.BOILER_SOLID.iconStack(), JEIRecipeTypes.BOILER_SOLID);
        registration.addRecipeCatalyst(MultiblockRegistry.BOILER_TANK.iconStack(), JEIRecipeTypes.BOILER_TANK);
        registration.addRecipeCatalyst(MultiblockRegistry.COOLING_TOWER.iconStack(), JEIRecipeTypes.COOLING_TOWER);
        registration.addRecipeCatalyst(MultiblockRegistry.DISTILLER.iconStack(), JEIRecipeTypes.DISTILLER);
        registration.addRecipeCatalyst(MultiblockRegistry.ELECTROLYTIC_CRUCIBLE_BATTERY.iconStack(), JEIRecipeTypes.ELECTROLYTIC_CRUCIBLE_BATTERY);
        registration.addRecipeCatalyst(MultiblockRegistry.GAS_TURBINE.iconStack(), JEIRecipeTypes.GAS_TURBINE);
        registration.addRecipeCatalyst(MultiblockRegistry.HEAT_EXCHANGER.iconStack(), JEIRecipeTypes.HEAT_EXCHANGER);
        registration.addRecipeCatalyst(MultiblockRegistry.RADIATOR.iconStack(), JEIRecipeTypes.RADIATOR);
        registration.addRecipeCatalyst(MultiblockRegistry.RADIATOR_HORIZONTAL.iconStack(), JEIRecipeTypes.RADIATOR);
        registration.addRecipeCatalyst(MultiblockRegistry.SOLAR_MELTER.iconStack(), JEIRecipeTypes.MELTING);
        registration.addRecipeCatalyst(MultiblockRegistry.MELTING_CRUCIBLE.iconStack(), JEIRecipeTypes.MELTING);
        registration.addRecipeCatalyst(MultiblockRegistry.SOLAR_TOWER.iconStack(), JEIRecipeTypes.SOLAR_TOWER);
        registration.addRecipeCatalyst(MultiblockRegistry.STEAM_TURBINE.iconStack(), JEIRecipeTypes.STEAM_TURBINE);
    }

    @Override public void registerGuiHandlers(@Nonnull IGuiHandlerRegistration registration) {
        Rect2i cokeOvenArea = new Rect2i(58, 36, 11, 13);
        JeiGuiHandlers.register(registration, AdvancedCokeOvenScreen.class, gui -> List.of(JeiGuiHandlers.clickableArea(cokeOvenArea, JEIRecipeTypes.advancedCokeOvenTypes().toArray(new RecipeType<?>[0]))));

        Rect2i boilerLiquidArea = new Rect2i(80, 20, 16, 47);
        JeiGuiHandlers.register(registration, BoilerLiquidScreen.class,
                gui -> List.of(JeiGuiHandlers.tankClickableArea(boilerLiquidArea, gui.getMenu().tanks.input1(), JEIRecipeTypes.BOILER_LIQUID)),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, boilerLiquidArea, gui.getMenu().tanks.input1().getFluid()));

        Rect2i boilerSolidArea = new Rect2i(81, 35, 14, 14);
        Rect2i boilerSolidSlot = new Rect2i(80, 53, 18, 18);
        JeiGuiHandlers.register(registration, BoilerSolidScreen.class,
                gui -> List.of(JeiGuiHandlers.clickableArea(boilerSolidArea, JEIRecipeTypes.BOILER_SOLID)),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.itemUnderMouse(ingredientManager, gui, mouseX, mouseY, boilerSolidSlot, gui.getMenu().getSlot(0).getItem()));

        registerTanks(registration, DistillerScreen.class, 19, 20, 51, 56, gui -> gui.getMenu().tanks.input(), 112, gui -> gui.getMenu().tanks.output(), gui -> JEIRecipeTypes.DISTILLER);
        registerTanks(registration, BoilerTankScreen.class, 18, 20, 51, 65, gui -> gui.getMenu().tanks.input(), 90, gui -> gui.getMenu().tanks.output(), gui -> JEIRecipeTypes.BOILER_TANK);
        registerTanks(registration, SolarScreen.class, 21, 16, 47, 102, gui -> gui.getMenu().inputTank, 126, gui -> gui.getMenu().outputTank, gui -> gui.isMelter ? JEIRecipeTypes.MELTING : JEIRecipeTypes.SOLAR_TOWER);
        registerTanks(registration, MeltingCrucibleScreen.class, 21, 16, 47, 102, gui -> gui.getMenu().inputTank, 126, gui -> gui.getMenu().outputTank, gui -> JEIRecipeTypes.MELTING);
    }

    private static <S extends AbstractContainerScreen<?>> void registerTanks(IGuiHandlerRegistration registration, Class<S> screen, int y, int width, int height, int firstX, Function<S, IFluidTank> first, int secondX, Function<S, IFluidTank> second, Function<S, RecipeType<?>> type) {
        Rect2i firstArea = new Rect2i(firstX, y, width, height);
        Rect2i secondArea = new Rect2i(secondX, y, width, height);
        JeiGuiHandlers.register(registration, screen,
                gui -> List.of(JeiGuiHandlers.tankClickableArea(firstArea, first.apply(gui), type.apply(gui)), JeiGuiHandlers.tankClickableArea(secondArea, second.apply(gui), type.apply(gui))),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, firstArea, first.apply(gui).getFluid())
                        .or(() -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, secondArea, second.apply(gui).getFluid())));
    }

    @Override public void onRuntimeAvailable(@Nonnull IJeiRuntime jeiRuntime) { ingredientManager = jeiRuntime.getIngredientManager(); }

    private List<AdvancedCokeOvenRecipe> getAdvancedCokeOvenCustomRecipes() {
        assert Minecraft.getInstance().level != null;
        return new ArrayList<>(AdvancedCokeOvenRecipe.RECIPES.getRecipes(Minecraft.getInstance().level));
    }
    private List<BoilerLiquidRecipe> getBoilerLiquidRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(BoilerLiquidRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<BoilerSolidRecipe> getBoilerSolidRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(BoilerSolidRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<BoilerTankRecipe> getBoilerRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(BoilerTankRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<CoolingTowerRecipe> getCoolingTowerRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(CoolingTowerRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<DistillerRecipe> getDistillerRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(DistillerRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<ElectrolyticCrucibleBatteryRecipe> getElectrolyticCrucibleBatteryRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(ElectrolyticCrucibleBatteryRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<GasTurbineRecipe> getGasTurbineRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(GasTurbineRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<HeatExchangerRecipe> getHeatExchangerRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(HeatExchangerRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<RadiatorRecipe> getRadiatorRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(RadiatorRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<MeltingCrucibleRecipe> getSolarMelterRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(MeltingCrucibleRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<SolarTowerRecipe> getSolarTowerRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(SolarTowerRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
    private List<SteamTurbineRecipe> getSteamTurbineRecipes() { assert Minecraft.getInstance().level != null; return new ArrayList<>(SteamTurbineRecipe.RECIPES.getRecipes(Minecraft.getInstance().level)); }
}
