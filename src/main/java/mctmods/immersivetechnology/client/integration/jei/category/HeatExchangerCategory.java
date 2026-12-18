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
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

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

        List<FluidStack> in0 = BuiltInRegistries.FLUID.getTag(recipe.input0Tag())
                .map(holders -> holders.stream()
                        .map(Holder::value)
                        .map(fluid -> new FluidStack(fluid, recipe.input0Amount()))
                        .toList())
                .orElse(List.of());

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 35, 12, in0, tankCapacity, recipe.input0Amount(), 16, 47);

        TagKey<Fluid> input1Tag = recipe.input1Tag();
        List<FluidStack> in1 = (input1Tag != null) ? BuiltInRegistries.FLUID.getTag(input1Tag)
                .map(holders -> holders.stream()
                        .map(Holder::value)
                        .map(fluid -> new FluidStack(fluid, recipe.input1Amount()))
                        .toList())
                .orElse(List.of()) : List.of();

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 12, 12, in1, tankCapacity, input1Tag != null ? recipe.input1Amount() : 0, 16, 47);

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 125, 12, List.of(recipe.output0), tankCapacity, recipe.output0.getAmount(), 16, 47);

        FluidStack out1 = (recipe.output1 != null && !recipe.output1.isEmpty()) ? recipe.output1 : FluidStack.EMPTY;
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 148, 12, List.of(out1), tankCapacity, recipe.output1 != null ? recipe.output1.getAmount() : 0, 16, 47);
    }

    private int getTankCapacity(@Nonnull HeatExchangerRecipe recipe) {
        int tankCapacity = Math.max(recipe.input0Amount(), recipe.output0.getAmount());
        if (recipe.input1Tag() != null) { tankCapacity = Math.max(tankCapacity, recipe.input1Amount()); }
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
