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
import mctmods.immersivetechnology.client.integration.jei.category.StyleNOXCategory;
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
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.integration.jei.JeiGuiHandlers;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.handlers.IGuiClickableArea;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.fluids.IFluidTank;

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
        registration.addRecipeCategories(new StyleNOXCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override public void registerRecipes(IRecipeRegistration registration) {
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
        registration.addRecipes(JEIRecipeTypes.STYLENOX, getStyleNOXRecipes());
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
        registration.addRecipeCatalyst(MultiblockRegistry.STYLENOX.iconStack(), JEIRecipeTypes.STYLENOX);
    }

    @Override public void registerGuiHandlers(@Nonnull IGuiHandlerRegistration registration) {
        JeiGuiHandlers.register(registration, AdvancedCokeOvenScreen.class, gui -> List.of(createAdvancedCokeOvenClickableArea()));
        JeiGuiHandlers.register(registration, BoilerLiquidScreen.class, gui -> List.of(createBoilerLiquidClickableArea(gui.getMenu().tanks.input1())),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(80, 20, 16, 47), gui.getMenu().tanks.input1().getFluid()));
        JeiGuiHandlers.register(registration, BoilerSolidScreen.class, gui -> List.of(createBoilerSolidClickableArea()),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.itemUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(80, 53, 18, 18), gui.getMenu().getSlot(0).getItem()));
        JeiGuiHandlers.register(registration, DistillerScreen.class, gui -> List.of(createDistillerClickableArea(56, gui.getMenu().tanks.input()), createDistillerClickableArea(112, gui.getMenu().tanks.output())),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(56, 19, 20, 51), gui.getMenu().tanks.input().getFluid())
                        .or(() -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(112, 19, 20, 51), gui.getMenu().tanks.output().getFluid())));
        JeiGuiHandlers.register(registration, BoilerTankScreen.class, gui -> List.of(createBoilerClickableArea(65, gui.getMenu().tanks.input()), createBoilerClickableArea(90, gui.getMenu().tanks.output())),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(65, 18, 20, 51), gui.getMenu().tanks.input().getFluid())
                        .or(() -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(90, 18, 20, 51), gui.getMenu().tanks.output().getFluid())));
        JeiGuiHandlers.register(registration, SolarScreen.class, gui -> List.of(createSolarClickableArea(102, gui.getMenu().inputTank, gui), createSolarClickableArea(126, gui.getMenu().outputTank, gui)),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(102, 21, 16, 47), gui.getMenu().inputTank.getFluid())
                        .or(() -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(126, 21, 16, 47), gui.getMenu().outputTank.getFluid())));
        JeiGuiHandlers.register(registration, MeltingCrucibleScreen.class, gui -> List.of(createMeltingClickableArea(102, gui.getMenu().inputTank), createMeltingClickableArea(126, gui.getMenu().outputTank)),
                (gui, mouseX, mouseY) -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(102, 21, 16, 47), gui.getMenu().inputTank.getFluid())
                        .or(() -> JeiGuiHandlers.fluidUnderMouse(ingredientManager, gui, mouseX, mouseY, new Rect2i(126, 21, 16, 47), gui.getMenu().outputTank.getFluid())));
    }

    private static IGuiClickableArea createAdvancedCokeOvenClickableArea() { return JeiGuiHandlers.clickableArea(new Rect2i(58, 36, 11, 13), JEIRecipeTypes.advancedCokeOvenTypes().toArray(RecipeType<?>[]::new)); }

    private static IGuiClickableArea createBoilerLiquidClickableArea(IFluidTank tank) { return JeiGuiHandlers.tankClickableArea(new Rect2i(80, 20, 16, 47), tank, JEIRecipeTypes.BOILER_LIQUID); }

    private static IGuiClickableArea createBoilerSolidClickableArea() { return JeiGuiHandlers.clickableArea(new Rect2i(81, 35, 14, 14), JEIRecipeTypes.BOILER_SOLID); }

    private static IGuiClickableArea createBoilerClickableArea(int x, IFluidTank tank) { return JeiGuiHandlers.tankClickableArea(new Rect2i(x, 18, 20, 51), tank, JEIRecipeTypes.BOILER_TANK); }

    private static IGuiClickableArea createDistillerClickableArea(int x, IFluidTank tank) { return JeiGuiHandlers.tankClickableArea(new Rect2i(x, 19, 20, 51), tank, JEIRecipeTypes.DISTILLER); }

    private static IGuiClickableArea createSolarClickableArea(int x, IFluidTank tank, SolarScreen gui) { return JeiGuiHandlers.tankClickableArea(new Rect2i(x, 21, 16, 47), tank, gui.isMelter ? JEIRecipeTypes.MELTING : JEIRecipeTypes.SOLAR_TOWER); }

    private static IGuiClickableArea createMeltingClickableArea(int x, IFluidTank tank) { return JeiGuiHandlers.tankClickableArea(new Rect2i(x, 21, 16, 47), tank, JEIRecipeTypes.MELTING); }

    @Override public void onRuntimeAvailable(@Nonnull IJeiRuntime jeiRuntime) { ingredientManager = jeiRuntime.getIngredientManager(); }

    private List<AdvancedCokeOvenRecipe> getAdvancedCokeOvenCustomRecipes() {
        assert Minecraft.getInstance().level != null;
        return AdvancedCokeOvenRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList();
    }
    private List<BoilerLiquidRecipe> getBoilerLiquidRecipes() { assert Minecraft.getInstance().level != null; return BoilerLiquidRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<BoilerSolidRecipe> getBoilerSolidRecipes() { assert Minecraft.getInstance().level != null; return BoilerSolidRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<BoilerTankRecipe> getBoilerRecipes() { assert Minecraft.getInstance().level != null; return BoilerTankRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<CoolingTowerRecipe> getCoolingTowerRecipes() { assert Minecraft.getInstance().level != null; return CoolingTowerRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<DistillerRecipe> getDistillerRecipes() { assert Minecraft.getInstance().level != null; return DistillerRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<ElectrolyticCrucibleBatteryRecipe> getElectrolyticCrucibleBatteryRecipes() { assert Minecraft.getInstance().level != null; return ElectrolyticCrucibleBatteryRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<GasTurbineRecipe> getGasTurbineRecipes() { assert Minecraft.getInstance().level != null; return GasTurbineRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<HeatExchangerRecipe> getHeatExchangerRecipes() { assert Minecraft.getInstance().level != null; return HeatExchangerRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<RadiatorRecipe> getRadiatorRecipes() { assert Minecraft.getInstance().level != null; return RadiatorRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<MeltingCrucibleRecipe> getSolarMelterRecipes() { assert Minecraft.getInstance().level != null; return MeltingCrucibleRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<SolarTowerRecipe> getSolarTowerRecipes() { assert Minecraft.getInstance().level != null; return SolarTowerRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<SteamTurbineRecipe> getSteamTurbineRecipes() { assert Minecraft.getInstance().level != null; return SteamTurbineRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
    private List<StyleNOXRecipe> getStyleNOXRecipes() { assert Minecraft.getInstance().level != null; return StyleNOXRecipe.RECIPES.getRecipes(Minecraft.getInstance().level).stream().map(RecipeHolder::value).toList(); }
}
