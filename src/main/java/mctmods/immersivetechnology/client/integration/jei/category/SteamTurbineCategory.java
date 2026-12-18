package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.common.recipes.SteamTurbineRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.integration.jei.BaseRecipeCategory;
import com.immersiveconvergence.api.integration.jei.JeiFluidSlots;
import com.immersiveconvergence.api.integration.jei.JeiTimeText;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.fluids.FluidStack;

public class SteamTurbineCategory extends BaseRecipeCategory<SteamTurbineRecipe> {
    private final IDrawableStatic tankOverlay;
    private final IDrawableAnimated turbineAndArrow;

    public SteamTurbineCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.STEAM_TURBINE, "block.immersivetechnology.steam_turbine");
        ResourceLocation background = Reference.makeTextureLocation("turbine_jei");
        setRecipeBackground(helper.createDrawable(background, 0, 0, 116, 69));
        setIcon(MultiblockRegistry.STEAM_TURBINE.iconStack());

        tankOverlay = helper.createDrawable(background, 118, 2, 16, 47);

        IDrawableStatic staticImage = helper.createDrawable(background, 0, 78, 32, 42);
        this.turbineAndArrow = helper.createAnimatedDrawable(staticImage, 200, IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull SteamTurbineRecipe recipe, @Nonnull IFocusGroup focuses) {
        int tankCapacity = getTankCapacity(recipe);

        List<FluidStack> inputs = BuiltInRegistries.FLUID.getTag(recipe.fluidTag())
                .map(holders -> holders.stream()
                        .map(Holder::value)
                        .map(fluid -> new FluidStack(fluid, recipe.amount()))
                        .toList())
                .orElse(List.of());

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 11, 11, inputs, tankCapacity, recipe.amount(), 16, 47);

        FluidStack fluidOut = (recipe.fluidOutput != null && !recipe.fluidOutput.isEmpty()) ? recipe.fluidOutput : FluidStack.EMPTY;
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 89, 11, List.of(fluidOut), tankCapacity, recipe.fluidOutput != null ? recipe.fluidOutput.getAmount() : 0, 16, 47);
    }

    private int getTankCapacity(@Nonnull SteamTurbineRecipe recipe) {
        int tankCapacity = recipe.amount();
        if (recipe.fluidOutput != null && !recipe.fluidOutput.isEmpty()) { tankCapacity = Math.max(tankCapacity, recipe.fluidOutput.getAmount()); }
        return tankCapacity;
    }

    @Override public void draw(@Nonnull SteamTurbineRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        getRecipeBackground().draw(guiGraphics, 0, 0);
        JeiTimeText.draw(guiGraphics, Minecraft.getInstance().font, recipe.getTotalProcessTime(), 44, 10);
        tankOverlay.draw(guiGraphics, 11, 11);
        tankOverlay.draw(guiGraphics, 89, 11);
        turbineAndArrow.draw(guiGraphics, 42, 18);
    }
}
