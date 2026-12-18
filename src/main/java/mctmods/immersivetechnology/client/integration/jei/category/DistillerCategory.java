package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.common.recipes.DistillerRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.Reference;
import mctmods.immersivetechnology.core.util.TranslationKey;

import com.immersiveconvergence.api.integration.jei.BaseRecipeCategory;
import com.immersiveconvergence.api.integration.jei.JeiFluidSlots;
import com.immersiveconvergence.api.integration.jei.JeiTimeText;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.fluids.FluidStack;

public class DistillerCategory extends BaseRecipeCategory<DistillerRecipe> {

    private final IDrawableStatic tankOverlay;

    public DistillerCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.DISTILLER, "block.immersivetechnology.distiller");

        ResourceLocation background = Reference.makeTextureLocation("distiller");
        setRecipeBackground(helper.createDrawable(background, 0, 0, 176, 74));
        setIcon(MultiblockRegistry.DISTILLER.iconStack());

        tankOverlay = helper.createDrawable(background, 176, 31, 20, 51);
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull DistillerRecipe recipe, @Nonnull IFocusGroup focuses) {
        int tankCapacity = getTankCapacity(recipe);

        List<FluidStack> inputs = BuiltInRegistries.FLUID.getTag(recipe.fluidTag())
                .map(holders -> holders.stream()
                        .map(Holder::value)
                        .map(fluid -> new FluidStack(fluid, recipe.amount()))
                        .toList())
                .orElse(List.of());

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 58, 21, inputs, tankCapacity, recipe.amount(), 16, 47);

        FluidStack fluidOut = (recipe.fluidOutput != null && !recipe.fluidOutput.isEmpty()) ? recipe.fluidOutput : FluidStack.EMPTY;
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 112, 21, List.of(fluidOut), tankCapacity, recipe.fluidOutput != null ? recipe.fluidOutput.getAmount() : 0, 16, 47);

        var itemSlot = builder.addSlot(RecipeIngredientRole.OUTPUT, 80, 35)
                .addItemStack(recipe.itemOutput.isEmpty() ? net.minecraft.world.item.ItemStack.EMPTY : recipe.itemOutput);

        itemSlot.addRichTooltipCallback((slotView, tooltip) ->
                slotView.getDisplayedIngredient(VanillaTypes.ITEM_STACK).ifPresent(stack ->
                        tooltip.add(Component.translatable(TranslationKey.CATEGORY_DISTILLER_CHANCE.getLocation(),
                                String.format("%.2f%%", recipe.chance * 100)))));
    }

    private int getTankCapacity(DistillerRecipe recipe) {
        int tankCapacity = recipe.amount();
        if (recipe.fluidOutput != null && !recipe.fluidOutput.isEmpty()) { tankCapacity = Math.max(tankCapacity, recipe.fluidOutput.getAmount()); }
        return tankCapacity;
    }

    @Override public void draw(@Nonnull DistillerRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        getRecipeBackground().draw(guiGraphics, 0, 0);
        JeiTimeText.draw(guiGraphics, Minecraft.getInstance().font, recipe.getTotalProcessTime(), 60, 6);
        tankOverlay.draw(guiGraphics, 55, 19);
        tankOverlay.draw(guiGraphics, 109, 19);
    }
}
