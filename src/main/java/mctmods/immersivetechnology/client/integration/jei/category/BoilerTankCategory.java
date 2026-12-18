package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.common.recipes.BoilerTankRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;
import mctmods.immersivetechnology.core.util.TranslationKey;

import com.immersiveconvergence.api.integration.jei.BaseRecipeCategory;
import com.immersiveconvergence.api.integration.jei.JeiFluidSlots;
import com.immersiveconvergence.api.integration.jei.JeiTimeText;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.fluids.FluidStack;

public class BoilerTankCategory extends BaseRecipeCategory<BoilerTankRecipe> {

    private final IDrawableStatic tankOverlay;

    public BoilerTankCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.BOILER_TANK, "block.immersivetechnology.boiler_tank");

        ResourceLocation background = Reference.makeTextureLocation("boiler_tank");
        IDrawableStatic back = helper.drawableBuilder(background, 0, 0, 176, 77)
                .setTextureSize(256, 256)
                .addPadding(0, 12, 0, 0)
                .build();

        setRecipeBackground(back);
        setIcon(MultiblockRegistry.BOILER_TANK.iconStack());

        tankOverlay = helper.createDrawable(background, 177, 31, 20, 51);
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull BoilerTankRecipe recipe, @Nonnull IFocusGroup focuses) {
        int tankCapacity = getTankCapacity(recipe);

        List<FluidStack> inputs = BuiltInRegistries.FLUID.getTag(recipe.fluidTag())
                .map(holders -> holders.stream()
                        .map(Holder::value)
                        .map(fluid -> new FluidStack(fluid, recipe.amount()))
                        .toList())
                .orElse(List.of());

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 67, 20, inputs, tankCapacity, recipe.amount(), 16, 47);
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 92, 20, List.of(recipe.output), tankCapacity, recipe.output.getAmount(), 16, 47);
    }

    private int getTankCapacity(@Nonnull BoilerTankRecipe recipe) { return Math.max(recipe.amount(), recipe.output.getAmount()); }

    @Override public void draw(@Nonnull BoilerTankRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        getRecipeBackground().draw(guiGraphics, 0, 0);
        Font font = Minecraft.getInstance().font;
        JeiTimeText.draw(guiGraphics, font, recipe.getTotalProcessTime(), 10, 10);
        String heat = TranslationKey.GUI_TEMPERATURE.text() + ": " + (int) recipe.requiredHeat;
        guiGraphics.drawString(font, heat, (getWidth() - font.width(heat)) / 2, getHeight() - 9, 0x404040, false);
        tankOverlay.draw(guiGraphics, 65, 18);
        tankOverlay.draw(guiGraphics, 90, 18);
    }
}
