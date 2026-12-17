package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.common.recipes.MeltingCrucibleRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;
import mctmods.immersivetechnology.core.util.TranslationKey;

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
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;

public class MeltingCrucibleCategory extends BaseRecipeCategory<MeltingCrucibleRecipe> {

    private final IDrawableStatic tankOverlay;

    public MeltingCrucibleCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.MELTING, "block.immersivetechnology.solar_melter");

        ResourceLocation background = Reference.makeTextureLocation("solar");
        IDrawableStatic back = helper.drawableBuilder(background, 0, 0, 176, 77)
                .setTextureSize(256, 256)
                .build();

        setRecipeBackground(back);
        setIcon(MultiblockRegistry.SOLAR_MELTER.iconStack());

        tankOverlay = helper.drawableBuilder(background, 177, 31, 20, 51)
                .setTextureSize(256, 256)
                .build();
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull MeltingCrucibleRecipe recipe, @Nonnull IFocusGroup focuses) {
        int tankCapacity = getTankCapacity(recipe);

        List<FluidStack> inputs = BuiltInRegistries.FLUID.getTag(recipe.inputTag())
                .map(holders -> holders.stream()
                        .map(Holder::value)
                        .map(fluid -> new FluidStack(fluid, recipe.inputAmount()))
                        .toList())
                .orElse(List.of());

        if (inputs.isEmpty()) {
            FluidStack dummy = new FluidStack(Fluids.LAVA, recipe.inputAmount());
            inputs = List.of(dummy);
        }

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 102, 21, inputs, tankCapacity, recipe.inputAmount(), 16, 47);

        FluidStack fluidOut = (recipe.fluidOutput != null && !recipe.fluidOutput.isEmpty()) ? recipe.fluidOutput : FluidStack.EMPTY;
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 126, 21, List.of(fluidOut), tankCapacity, recipe.fluidOutput != null ? recipe.fluidOutput.getAmount() : 0, 16, 47);
    }

    private int getTankCapacity(@Nonnull MeltingCrucibleRecipe recipe) {
        int tankCapacity = recipe.inputAmount();
        if (recipe.fluidOutput != null && !recipe.fluidOutput.isEmpty()) { tankCapacity = Math.max(tankCapacity, recipe.fluidOutput.getAmount()); }
        return tankCapacity;
    }

    @Override public void draw(@Nonnull MeltingCrucibleRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        getRecipeBackground().draw(guiGraphics, 0, 0);

        tankOverlay.draw(guiGraphics, 100, 19);
        tankOverlay.draw(guiGraphics, 124, 19);

        Font font = Minecraft.getInstance().font;

        Component timeComponent = Component.translatable(TranslationKey.CATEGORY_SOLAR_MELTER_TIME.getLocation(), recipe.getTotalProcessTime(), recipe.inputAmount())
                .withStyle(style -> style.withColor(TextColor.fromRgb(0xAAAAAA)));
        int timeWidth = font.width(timeComponent);
        int timeX = 122 - timeWidth / 2;
        guiGraphics.drawString(font, timeComponent, timeX, 0, 0xAAAAAA, true);

        Component tempComponent = Component.translatable(TranslationKey.CATEGORY_SOLAR_MELTER_TEMP.getLocation(), recipe.requiredTemp)
                .withStyle(style -> style.withColor(TextColor.fromRgb(0xAAAAAA)));
        int tempWidth = font.width(tempComponent);
        int tempX = 122 - tempWidth / 2;
        guiGraphics.drawString(font, tempComponent, tempX, 9, 0xAAAAAA, true);
    }
}
