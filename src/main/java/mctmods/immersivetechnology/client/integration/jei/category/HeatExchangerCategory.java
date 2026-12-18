package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.common.recipes.HeatExchangerRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;
import mctmods.immersivetechnology.core.util.TranslationKey;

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
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;

public class HeatExchangerCategory extends BaseRecipeCategory<HeatExchangerRecipe> {

    private final IDrawableStatic tankOverlay;
    private final IDrawableAnimated arrow;
    private final IDrawableAnimated drops;

    public HeatExchangerCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.HEAT_EXCHANGER, "block.immersivetechnology.heat_exchanger");

        ResourceLocation background = Reference.makeTextureLocation("heat_exchanger_jei");
        setRecipeBackground(helper.createDrawable(background, 0, 0, 176, 64));
        setIcon(MultiblockRegistry.HEAT_EXCHANGER.iconStack());

        tankOverlay = helper.createDrawable(background, 178, 2, 16, 47);

        arrow = helper.drawableBuilder(background, 196, 0, 32, 9)
                .buildAnimated(200, IDrawableAnimated.StartDirection.LEFT, false);

        drops = helper.drawableBuilder(background, 196, 9, 20, 15)
                .buildAnimated(200, IDrawableAnimated.StartDirection.BOTTOM, false);
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull HeatExchangerRecipe recipe, @Nonnull IFocusGroup focuses) {
        int tankCapacity = getTankCapacity(recipe);

        List<FluidStack> in0 = recipe.input0.getMatchingFluidStacks().stream()
                .map(fs -> {
                    FluidStack copy = fs.copy();
                    copy.setAmount(recipe.input0.getAmount());
                    return copy;
                })
                .toList();

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 35, 12, in0, tankCapacity, recipe.input0.getAmount(), 16, 47);

        List<FluidStack> in1 = (recipe.input1 != null) ? recipe.input1.getMatchingFluidStacks().stream()
                .map(fs -> {
                    FluidStack copy = fs.copy();
                    copy.setAmount(recipe.input1.getAmount());
                    return copy;
                })
                .toList() : List.of();

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 12, 12, in1, tankCapacity, recipe.input1 != null ? recipe.input1.getAmount() : 0, 16, 47);

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 125, 12, List.of(recipe.output0), tankCapacity, recipe.output0.getAmount(), 16, 47);

        FluidStack out1 = (recipe.output1 != null && !recipe.output1.isEmpty()) ? recipe.output1 : FluidStack.EMPTY;
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 148, 12, List.of(out1), tankCapacity, recipe.output1 != null ? recipe.output1.getAmount() : 0, 16, 47);
    }

    private int getTankCapacity(@Nonnull HeatExchangerRecipe recipe) {
        int tankCapacity = Math.max(recipe.input0.getAmount(), recipe.output0.getAmount());
        if (recipe.input1 != null) { tankCapacity = Math.max(tankCapacity, recipe.input1.getAmount()); }
        if (recipe.output1 != null && !recipe.output1.isEmpty()) { tankCapacity = Math.max(tankCapacity, recipe.output1.getAmount()); }
        return tankCapacity;
    }

    @Override public void draw(@Nonnull HeatExchangerRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics graphics, double mouseX, double mouseY) {
        getRecipeBackground().draw(graphics, 0, 0);
        Font font = Minecraft.getInstance().font;
        JeiTimeText.draw(graphics, font, recipe.getTotalProcessTime(), 74, 8);
        graphics.drawString(font, TranslationKey.GUI_IF_PER_TICK.format(recipe.getTotalProcessEnergy() / recipe.getTotalProcessTime()), 61, 20, 0x8B8B8B, true);
        tankOverlay.draw(graphics, 35, 12);
        tankOverlay.draw(graphics, 12, 12);
        tankOverlay.draw(graphics, 125, 12);
        tankOverlay.draw(graphics, 148, 12);

        arrow.draw(graphics, 73, 50);
        drops.draw(graphics, 73, 40);
    }
}
