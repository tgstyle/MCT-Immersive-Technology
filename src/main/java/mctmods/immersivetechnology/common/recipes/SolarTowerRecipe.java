package mctmods.immersivetechnology.common.recipes;

import mctmods.immersivetechnology.common.util.ITFluidRecipeIndex;
import mctmods.immersivetechnology.common.util.ITRecipeList;
import mctmods.immersivetechnology.core.config.Config;

import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class SolarTowerRecipe extends ICRecipeBase {
    public static float timeModifier = 1;
    public final FluidStack fluidOutput;
    public final FluidStack fluidInput;
    public final double requiredTemp;

    public SolarTowerRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time) { this(fluidOutput, fluidInput, time, defaultTemperature()); }

    public SolarTowerRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time, double requiredTemp) {
        this.fluidOutput = fluidOutput;
        this.fluidInput = fluidInput;
        this.requiredTemp = requiredTemp;
        this.totalProcessTime = (int) Math.floor(time * timeModifier);
        this.fluidInputList = Lists.newArrayList(this.fluidInput);
        this.fluidOutputList = Lists.newArrayList(this.fluidOutput);
    }

    public static double defaultTemperature() { return Config.ITConfig.Multiblocks.solarTower.solarTower_heat_workingTemperature; }

    public static final ITRecipeList<SolarTowerRecipe> recipeList = new ITRecipeList<>();
    private static final ITFluidRecipeIndex<SolarTowerRecipe> index = new ITFluidRecipeIndex<>(recipeList, recipe -> recipe.fluidInput);

    public static SolarTowerRecipe addRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time) { return addRecipe(new SolarTowerRecipe(fluidOutput, fluidInput, time)); }

    public static SolarTowerRecipe addRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time, double requiredTemp) { return addRecipe(new SolarTowerRecipe(fluidOutput, fluidInput, time, requiredTemp)); }

    public static SolarTowerRecipe addRecipe(SolarTowerRecipe recipe) {
        recipeList.add(recipe);
        return recipe;
    }

    public static void removeRecipe(FluidStack fluidInput) {
        recipeList.removeIf(recipe -> recipe != null && recipe.fluidInput.isFluidEqual(fluidInput));
    }

    public static SolarTowerRecipe findRecipe(FluidStack fluidInput) {
        return index.find(fluidInput, r -> fluidInput.containsFluid(r.fluidInput));
    }

    @Override public int getMultipleProcessTicks() { return 0; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag("input", fluidInput.writeToNBT(new NBTTagCompound()));
        return nbt;
    }

    public static SolarTowerRecipe loadFromNBT(NBTTagCompound nbt) {
        FluidStack fluidInput = FluidStack.loadFluidStackFromNBT(nbt.getCompoundTag("input"));
        return findRecipe(fluidInput);
    }

}
