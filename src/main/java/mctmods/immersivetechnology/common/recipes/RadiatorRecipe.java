package mctmods.immersivetechnology.common.recipes;

import mctmods.immersivetechnology.common.util.ITFluidRecipeIndex;
import mctmods.immersivetechnology.common.util.ITRecipeList;

import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class RadiatorRecipe extends ICRecipeBase {
    public static float timeModifier = 1;
    public final FluidStack fluidOutput;
    public final FluidStack fluidInput;

    public RadiatorRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time) {
        this.fluidOutput = fluidOutput;
        this.fluidInput = fluidInput;
        this.totalProcessTime = (int) Math.floor(time * timeModifier);
        this.fluidInputList = Lists.newArrayList(this.fluidInput);
        this.fluidOutputList = Lists.newArrayList(this.fluidOutput);
    }

    public static final ITRecipeList<RadiatorRecipe> recipeList = new ITRecipeList<>();
    private static final ITFluidRecipeIndex<RadiatorRecipe> index = new ITFluidRecipeIndex<>(recipeList, recipe -> recipe.fluidInput);

    public static RadiatorRecipe addRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time) { return addRecipe(new RadiatorRecipe(fluidOutput, fluidInput, time)); }

    public static RadiatorRecipe addRecipe(RadiatorRecipe recipe) {
        recipeList.add(recipe);
        return recipe;
    }

    public static void removeRecipe(FluidStack fluidInput) {
        recipeList.removeIf(recipe -> recipe != null && recipe.fluidInput.isFluidEqual(fluidInput));
    }

    public static RadiatorRecipe findRecipe(FluidStack fluidInput) {
        return index.find(fluidInput, r -> fluidInput.containsFluid(r.fluidInput));
    }

    @Override public int getMultipleProcessTicks() { return 0; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag("input", fluidInput.writeToNBT(new NBTTagCompound()));
        return nbt;
    }

    public static RadiatorRecipe loadFromNBT(NBTTagCompound nbt) {
        FluidStack fluidInput = FluidStack.loadFluidStackFromNBT(nbt.getCompoundTag("input"));
        return findRecipe(fluidInput);
    }
}
