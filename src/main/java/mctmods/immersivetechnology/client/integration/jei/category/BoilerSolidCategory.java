package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.client.integration.jei.JeiHeatText;
import mctmods.immersivetechnology.common.recipes.BoilerSolidRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.integration.jei.BaseRecipeCategory;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class BoilerSolidCategory extends BaseRecipeCategory<BoilerSolidRecipe> {

    public BoilerSolidCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.BOILER_SOLID, "block.immersivetechnology.boiler_solid");

        ResourceLocation background = Reference.makeTextureLocation("boiler_solid");
        IDrawableStatic back = helper.drawableBuilder(background, 0, 0, 176, 77)
                .setTextureSize(256, 256)
                .build();

        setRecipeBackground(back);
        setIcon(MultiblockRegistry.BOILER_SOLID.iconStack());
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull BoilerSolidRecipe recipe, @Nonnull IFocusGroup focuses) {
        List<ItemStack> inputs = Arrays.stream(recipe.input.getMatchingStacks())
                .map(stack -> {
                    ItemStack copy = stack.copy();
                    copy.setCount(recipe.input.getCount());
                    return copy;
                })
                .toList();

        builder.addSlot(RecipeIngredientRole.INPUT, 44, 34)
                .addIngredients(VanillaTypes.ITEM_STACK, inputs);
    }

    @Override public void draw(@Nonnull BoilerSolidRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        getRecipeBackground().draw(guiGraphics, 0, 0);
        JeiHeatText.drawBoiler(guiGraphics, recipe.getHeatPerTick(), recipe.getTargetHeat());
    }
}
