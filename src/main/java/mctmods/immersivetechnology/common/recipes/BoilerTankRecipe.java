package mctmods.immersivetechnology.common.recipes;

import mctmods.immersivetechnology.common.util.ITFluidRecipeIndex;
import mctmods.immersivetechnology.common.util.ITRecipeList;

import com.google.common.collect.Lists;
import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.immersiveconvergence.core.config.ICCommonConfig;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class BoilerTankRecipe extends ICRecipeBase {
    public static float timeModifier = 1;
    public final FluidStack fluidOutput;
    public final FluidStack fluidInput;
    public final double requiredHeat;

    public BoilerTankRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time, double requiredHeat) {
        this.fluidOutput = fluidOutput;
        this.fluidInput = fluidInput;
        this.totalProcessTime = (int) Math.floor(time * timeModifier);
        this.requiredHeat = Math.min(requiredHeat, ICCommonConfig.heat.maxHeat);
        this.fluidInputList = Lists.newArrayList(this.fluidInput);
        this.fluidOutputList = Lists.newArrayList(this.fluidOutput);
    }

    public static final ITRecipeList<BoilerTankRecipe> recipeList = new ITRecipeList<>();
    private static final ITFluidRecipeIndex<BoilerTankRecipe> index = new ITFluidRecipeIndex<>(recipeList, recipe -> recipe.fluidInput);

    public static BoilerTankRecipe addRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time, double requiredHeat) { return addRecipe(new BoilerTankRecipe(fluidOutput, fluidInput, time, requiredHeat)); }

    public static BoilerTankRecipe addRecipe(BoilerTankRecipe recipe) {
        recipeList.add(recipe);
        return recipe;
    }

    public static void removeRecipe(FluidStack fluidInput) {
        recipeList.removeIf(recipe -> recipe != null && recipe.fluidInput.isFluidEqual(fluidInput));
    }

    public static BoilerTankRecipe findRecipe(FluidStack fluidInput) {
        return index.find(fluidInput, r -> fluidInput.containsFluid(r.fluidInput));
    }

    @Override public int getMultipleProcessTicks() { return 0; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag("input", fluidInput.writeToNBT(new NBTTagCompound()));
        return nbt;
    }

    public static BoilerTankRecipe loadFromNBT(NBTTagCompound nbt) {
        FluidStack fluidInput = FluidStack.loadFluidStackFromNBT(nbt.getCompoundTag("input"));
        return findRecipe(fluidInput);
    }
}
