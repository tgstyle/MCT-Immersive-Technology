package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.client.integration.jei.JeiHeatText;
import mctmods.immersivetechnology.common.recipes.BoilerLiquidRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.integration.jei.BaseRecipeCategory;
import com.immersiveconvergence.api.integration.jei.JeiFluidSlots;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;

public class BoilerLiquidCategory extends BaseRecipeCategory<BoilerLiquidRecipe> {

    private final IDrawableStatic tankOverlay;

    public BoilerLiquidCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.BOILER_LIQUID, "block.immersivetechnology.boiler_liquid");

        ResourceLocation background = Reference.makeTextureLocation("boiler_liquid");
        IDrawableStatic back = helper.drawableBuilder(background, 0, 0, 176, 77)
                .setTextureSize(256, 256)
                .build();

        setRecipeBackground(back);
        setIcon(MultiblockRegistry.BOILER_LIQUID.iconStack());

        tankOverlay = helper.createDrawable(background, 177, 31, 20, 51);
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull BoilerLiquidRecipe recipe, @Nonnull IFocusGroup focuses) {
        int tankCapacity = getTankCapacity(recipe);

        List<FluidStack> inputs = BuiltInRegistries.FLUID.getTag(recipe.fluidTag())
                .map(holders -> holders.stream()
                        .map(Holder::value)
                        .map(fluid -> new FluidStack(fluid, tankCapacity))
                        .toList())
                .orElse(List.of());

        if (inputs.isEmpty()) {
            inputs = List.of(new FluidStack(Fluids.LAVA, tankCapacity));
        }

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 80, 20, inputs, tankCapacity, tankCapacity, 16, 47);
    }

    private int getTankCapacity(@Nonnull BoilerLiquidRecipe recipe) { return recipe.amount(); }

    @Override public void draw(@Nonnull BoilerLiquidRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        getRecipeBackground().draw(guiGraphics, 0, 0);
        JeiHeatText.drawBoiler(guiGraphics, recipe.getHeatPerTick(), recipe.getTargetHeat());
        tankOverlay.draw(guiGraphics, 78, 18);
    }
}
