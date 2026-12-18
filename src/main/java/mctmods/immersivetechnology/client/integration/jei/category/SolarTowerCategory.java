package mctmods.immersivetechnology.client.integration.jei.category;

import mctmods.immersivetechnology.client.integration.jei.JEIRecipeTypes;
import mctmods.immersivetechnology.common.recipes.SolarTowerRecipe;
import mctmods.immersivetechnology.core.config.ServerConfig;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;
import mctmods.immersivetechnology.core.util.TranslationKey;

import com.immersiveconvergence.api.integration.jei.BaseRecipeCategory;
import com.immersiveconvergence.api.integration.jei.JeiFluidSlots;
import com.immersiveconvergence.api.integration.jei.JeiTimeText;
import java.text.DecimalFormat;
import java.util.List;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.ITickTimer;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;

public class SolarTowerCategory extends BaseRecipeCategory<SolarTowerRecipe> {

    private static final DecimalFormat TIME_FORMAT = new DecimalFormat("#.####");
    private final SolarPanel panel;
    private final ITickTimer reflectorTimer;

    public SolarTowerCategory(IGuiHelper helper) {
        super(helper, JEIRecipeTypes.SOLAR_TOWER, "block.immersivetechnology.solar_tower");

        panel = new SolarPanel(helper);
        reflectorTimer = helper.createTickTimer(200, 3, false);
        setRecipeBackground(panel.background());
        setIcon(MultiblockRegistry.SOLAR_TOWER.iconStack());
    }

    @Override public void setRecipe(@Nonnull IRecipeLayoutBuilder builder, @Nonnull SolarTowerRecipe recipe, @Nonnull IFocusGroup focuses) {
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

    private int getTankCapacity(@Nonnull SolarTowerRecipe recipe) {
        int tankCapacity = recipe.inputAmount();
        if (recipe.fluidOutput != null && !recipe.fluidOutput.isEmpty()) { tankCapacity = Math.max(tankCapacity, recipe.fluidOutput.getAmount()); }
        return tankCapacity;
    }

    @Override public void draw(@Nonnull SolarTowerRecipe recipe, @Nonnull IRecipeSlotsView recipeSlotsView, @Nonnull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        panel.draw(guiGraphics, TranslationKey.CATEGORY_SOLAR_TOWER_TEMP, recipe.requiredTemp);
        panel.drawReflectors(guiGraphics, reflectorTimer.getValue());
        float ticks = recipe.getTotalProcessTime() / ((float) ServerConfig.solarTowerSpeedMultiplier * (reflectorTimer.getValue() + 1));
        JeiTimeText.draw(guiGraphics, Minecraft.getInstance().font, ticks, TIME_FORMAT, 24, 10);
    }
}
