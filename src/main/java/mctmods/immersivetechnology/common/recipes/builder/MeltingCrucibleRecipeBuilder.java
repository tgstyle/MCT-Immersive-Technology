package mctmods.immersivetechnology.common.recipes.builder;

import mctmods.immersivetechnology.common.recipes.MeltingCrucibleRecipe;

import com.immersiveconvergence.api.crafting.ICFinishedRecipe;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;

public class MeltingCrucibleRecipeBuilder extends ICFinishedRecipe<MeltingCrucibleRecipeBuilder> {
    private MeltingCrucibleRecipeBuilder() { super(MeltingCrucibleRecipe.SERIALIZER.get()); }

    public static MeltingCrucibleRecipeBuilder builder() { return new MeltingCrucibleRecipeBuilder(); }

    public MeltingCrucibleRecipeBuilder addInput(TagKey<Fluid> tag, int amount) { return addFluidTag("input", tag, amount); }

    public MeltingCrucibleRecipeBuilder addOutput(FluidStack output) { return addFluid("output", output); }

    public MeltingCrucibleRecipeBuilder addOutput(Fluid fluid, int amount) { return addOutput(new FluidStack(fluid, amount)); }

    public MeltingCrucibleRecipeBuilder setRequiredTemp(double temp) { return addWriter(json -> json.addProperty("requiredTemp", temp)); }
}
