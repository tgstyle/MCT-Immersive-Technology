package mctmods.immersivetechnology.common.recipes.builder;

import mctmods.immersivetechnology.common.recipes.BoilerTankRecipe;

import com.immersiveconvergence.api.crafting.ICFinishedRecipe;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;

public class BoilerTankRecipeBuilder extends ICFinishedRecipe<BoilerTankRecipeBuilder> {
    public BoilerTankRecipeBuilder() {
        super(BoilerTankRecipe.SERIALIZER.get());
        this.maxInputCount = 1;
    }

    public static BoilerTankRecipeBuilder builder(TagKey<Fluid> inputTag, int inputAmount) { return new BoilerTankRecipeBuilder().addFluidTag("input", inputTag, inputAmount); }

    public BoilerTankRecipeBuilder addOutput(Fluid outputFluid, int outputAmount) { return addFluid("result", new FluidStack(outputFluid, outputAmount)); }

    public BoilerTankRecipeBuilder setRequiredHeat(double requiredHeat) { return this.addWriter((jsonObject) -> jsonObject.addProperty("requiredHeat", requiredHeat)); }
}
