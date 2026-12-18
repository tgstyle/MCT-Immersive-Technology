package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.common.recipes.ElectrolyticCrucibleBatteryRecipe;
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
import net.neoforged.neoforge.fluids.FluidStack;

public class ElectrolyticCrucibleBatteryCategory extends BaseRecipeCategory<ElectrolyticCrucibleBatteryRecipe> {

    private final IDrawableStatic tankOverlay;
    private final IDrawableAnimated arrow;

    public ElectrolyticCrucibleBatteryCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.ELECTROLYTIC_CRUCIBLE_BATTERY, "block.immersivetechnology.electrolytic_crucible_battery");

        ResourceLocation background = Reference.makeTextureLocation("electrolytic_crucible_battery_jei");
        setRecipeBackground(helper.createDrawable(background, 0, 0, 176, 64));
        setIcon(MultiblockRegistry.ELECTROLYTIC_CRUCIBLE_BATTERY.iconStack());

        tankOverlay = helper.createDrawable(background, 178, 2, 16, 47);

        IDrawableStatic arrowStatic = helper.createDrawable(background, 196, 0, 32, 18);
        arrow = helper.createAnimatedDrawable(arrowStatic, 200, IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull ElectrolyticCrucibleBatteryRecipe recipe, @Nonnull IFocusGroup focuses) {
        int tankCapacity = getTankCapacity(recipe);

        List<FluidStack> inputs = BuiltInRegistries.FLUID.getTag(recipe.fluidTag())
                .map(holders -> holders.stream()
                        .map(Holder::value)
                        .map(fluid -> new FluidStack(fluid, recipe.amount()))
                        .toList())
                .orElse(List.of());

        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.INPUT, 12, 12, inputs, tankCapacity, recipe.amount(), 16, 47);

        FluidStack out0 = (recipe.fluidOutput0 != null && !recipe.fluidOutput0.isEmpty()) ? recipe.fluidOutput0 : FluidStack.EMPTY;
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 102, 12, List.of(out0), tankCapacity, recipe.fluidOutput0 != null ? recipe.fluidOutput0.getAmount() : 0, 16, 47);

        FluidStack out1 = (recipe.fluidOutput1 != null && !recipe.fluidOutput1.isEmpty()) ? recipe.fluidOutput1 : FluidStack.EMPTY;
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 125, 12, List.of(out1), tankCapacity, recipe.fluidOutput1 != null ? recipe.fluidOutput1.getAmount() : 0, 16, 47);

        FluidStack out2 = (recipe.fluidOutput2 != null && !recipe.fluidOutput2.isEmpty()) ? recipe.fluidOutput2 : FluidStack.EMPTY;
        JeiFluidSlots.fluidSlot(builder, RecipeIngredientRole.OUTPUT, 148, 12, List.of(out2), tankCapacity, recipe.fluidOutput2 != null ? recipe.fluidOutput2.getAmount() : 0, 16, 47);
    }

    private int getTankCapacity(@Nonnull ElectrolyticCrucibleBatteryRecipe recipe) {
        int tankCapacity = recipe.amount();
        if (recipe.fluidOutput0 != null && !recipe.fluidOutput0.isEmpty()) { tankCapacity = Math.max(tankCapacity, recipe.fluidOutput0.getAmount()); }
        if (recipe.fluidOutput1 != null && !recipe.fluidOutput1.isEmpty()) { tankCapacity = Math.max(tankCapacity, recipe.fluidOutput1.getAmount()); }
        if (recipe.fluidOutput2 != null && !recipe.fluidOutput2.isEmpty()) { tankCapacity = Math.max(tankCapacity, recipe.fluidOutput2.getAmount()); }
        return tankCapacity;
    }

    @Override public void draw(@Nonnull ElectrolyticCrucibleBatteryRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        getRecipeBackground().draw(guiGraphics, 0, 0);
        Font font = Minecraft.getInstance().font;
        JeiTimeText.draw(guiGraphics, font, recipe.getTotalProcessTime(), 54, 8);
        guiGraphics.drawString(font, TranslationKey.GUI_IF_PER_TICK.format(recipe.getTotalProcessEnergy() / recipe.getTotalProcessTime()), 41, 20, 0x8B8B8B, true);

        tankOverlay.draw(guiGraphics, 11, 11);
        tankOverlay.draw(guiGraphics, 101, 12);
        tankOverlay.draw(guiGraphics, 124, 12);
        tankOverlay.draw(guiGraphics, 147, 12);

        arrow.draw(guiGraphics, 50, 39);
    }
}
