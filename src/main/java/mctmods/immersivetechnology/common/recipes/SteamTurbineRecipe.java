package mctmods.immersivetechnology.common.recipes;

import mctmods.immersivetechnology.common.util.ITFluidRecipeIndex;
import mctmods.immersivetechnology.common.util.ITRecipeList;
import mctmods.immersivetechnology.core.config.Config.ITConfig.Multiblocks;

import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class SteamTurbineRecipe extends ICRecipeBase {
    public static float timeModifier = 1;
    public final FluidStack fluidOutput;
    public final FluidStack fluidInput;
    public final float torque;

    public SteamTurbineRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time) { this(fluidOutput, fluidInput, time, defaultTorque()); }

    public SteamTurbineRecipe(FluidStack fluidOutput, FluidStack fluidInput, int time, float torque) {
        this.fluidOutput = fluidOutput;
        this.fluidInput = fluidInput;
        this.totalProcessTime = (int) Math.floor(time * timeModifier);
        this.fluidInputList = Lists.newArrayList(this.fluidInput);
        this.fluidOutputList = Lists.newArrayList();
        if (this.fluidOutput != null) { this.fluidOutputList.add(this.fluidOutput); }
        this.torque = torque;
    }

    public static float defaultTorque() { return Multiblocks.steamTurbine.steamTurbine_torque; }

    public static final ITRecipeList<SteamTurbineRecipe> recipeList = new ITRecipeList<>();
    private static final ITFluidRecipeIndex<SteamTurbineRecipe> index = new ITFluidRecipeIndex<>(recipeList, recipe -> recipe.fluidInput);

    public static void addFuel(FluidStack fluidOutput, FluidStack fluidInput, int time) { addFuel(new SteamTurbineRecipe(fluidOutput, fluidInput, time)); }

    public static void addFuel(FluidStack fluidOutput, FluidStack fluidInput, int time, float torque) { addFuel(new SteamTurbineRecipe(fluidOutput, fluidInput, time, torque)); }

    public static SteamTurbineRecipe addFuel(SteamTurbineRecipe recipe) {
        recipeList.add(recipe);
        return recipe;
    }

    public static void removeFuel(FluidStack fluidInput) {
        recipeList.removeIf(recipe -> recipe != null && recipe.fluidInput.isFluidEqual(fluidInput));
    }

    public static SteamTurbineRecipe findFuel(FluidStack fluidInput) {
        return index.find(fluidInput, r -> fluidInput.containsFluid(r.fluidInput));
    }

    @Override public int getMultipleProcessTicks() { return 0; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag("input", fluidInput.writeToNBT(new NBTTagCompound()));
        return nbt;
    }

    public static SteamTurbineRecipe loadFromNBT(NBTTagCompound nbt) {
        FluidStack fluidInput = FluidStack.loadFluidStackFromNBT(nbt.getCompoundTag("input"));
        return findFuel(fluidInput);
    }

}
