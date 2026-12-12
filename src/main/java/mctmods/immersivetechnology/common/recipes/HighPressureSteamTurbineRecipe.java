package mctmods.immersivetechnology.common.recipes;

import mctmods.immersivetechnology.common.util.ITFluidRecipeIndex;
import mctmods.immersivetechnology.common.util.ITRecipeList;
import mctmods.immersivetechnology.core.config.Config.ITConfig.Multiblocks;

import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class HighPressureSteamTurbineRecipe extends ICRecipeBase {
    public static float timeModifier = 1;
    public final FluidStack fluidOutput;
    public final FluidStack fluidInput;
    public final float torque;

    public HighPressureSteamTurbineRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time) { this(fluidOutput, fluidInput, time, defaultTorque()); }

    public HighPressureSteamTurbineRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time, float torque) {
        this.fluidOutput = fluidOutput;
        this.fluidInput = fluidInput;
        this.totalProcessTime = (int) Math.floor(time * timeModifier);
        this.fluidInputList = Lists.newArrayList(this.fluidInput);
        this.fluidOutputList = Lists.newArrayList();
        if (this.fluidOutput != null) { this.fluidOutputList.add(this.fluidOutput); }
        this.torque = torque;
    }

    public static float defaultTorque() { return Multiblocks.highPressureSteamTurbine.highPressureSteamTurbine_torque; }

    public static final ITRecipeList<HighPressureSteamTurbineRecipe> recipeList = new ITRecipeList<>();
    private static final ITFluidRecipeIndex<HighPressureSteamTurbineRecipe> index = new ITFluidRecipeIndex<>(recipeList, recipe -> recipe.fluidInput);

    public static void addFuel(FluidStack fluidOutput, FluidStack fluidInput, int time) { addFuel(new HighPressureSteamTurbineRecipe(fluidOutput, fluidInput, time)); }

    public static void addFuel(FluidStack fluidOutput, FluidStack fluidInput, int time, float torque) { addFuel(new HighPressureSteamTurbineRecipe(fluidOutput, fluidInput, time, torque)); }

    public static HighPressureSteamTurbineRecipe addFuel(HighPressureSteamTurbineRecipe recipe) {
        recipeList.add(recipe);
        return recipe;
    }

    public static void removeFuel(FluidStack fluidInput) {
        recipeList.removeIf(recipe -> recipe != null && recipe.fluidInput.isFluidEqual(fluidInput));
    }

    public static HighPressureSteamTurbineRecipe findFuel(FluidStack fluidInput) {
        return index.find(fluidInput, r -> fluidInput.containsFluid(r.fluidInput));
    }

    @Override public int getMultipleProcessTicks() { return 0; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag("input", fluidInput.writeToNBT(new NBTTagCompound()));
        return nbt;
    }

    public static HighPressureSteamTurbineRecipe loadFromNBT(NBTTagCompound nbt) {
        FluidStack fluidInput = FluidStack.loadFluidStackFromNBT(nbt.getCompoundTag("input"));
        return findFuel(fluidInput);
    }

}
