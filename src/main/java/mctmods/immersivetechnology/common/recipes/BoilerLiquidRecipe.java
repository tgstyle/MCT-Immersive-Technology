package mctmods.immersivetechnology.common.recipes;

import mctmods.immersivetechnology.common.util.ITFluidRecipeIndex;
import mctmods.immersivetechnology.common.util.ITRecipeList;

import com.google.common.collect.Lists;
import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.immersiveconvergence.core.config.ICCommonConfig;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class BoilerLiquidRecipe extends ICRecipeBase {
    public static float timeModifier = 1;
    public final FluidStack fluidInput;
    public final double heatPerTick;
    public final double targetHeat;

    public BoilerLiquidRecipe(FluidStack fluidInput, int time, double heatPerTick, double targetHeat) {
        this.fluidInput = fluidInput;
        this.totalProcessTime = (int) Math.floor(time * timeModifier);
        this.heatPerTick = heatPerTick;
        this.targetHeat = Math.min(targetHeat, ICCommonConfig.heat.maxHeat);
        this.fluidInputList = Lists.newArrayList(this.fluidInput);
    }

    public static final ITRecipeList<BoilerLiquidRecipe> fuelList = new ITRecipeList<>();
    private static final ITFluidRecipeIndex<BoilerLiquidRecipe> index = new ITFluidRecipeIndex<>(fuelList, recipe -> recipe.fluidInput);

    public static BoilerLiquidRecipe addFuel(FluidStack fluidInput, int time, double heatPerTick, double targetHeat) { return addFuel(new BoilerLiquidRecipe(fluidInput, time, heatPerTick, targetHeat)); }

    public static BoilerLiquidRecipe addFuel(BoilerLiquidRecipe recipe) {
        fuelList.add(recipe);
        return recipe;
    }

    public static void removeFuel(FluidStack fluidInput) {
        fuelList.removeIf(recipe -> recipe != null && recipe.fluidInput.isFluidEqual(fluidInput));
    }

    public static BoilerLiquidRecipe findFuel(FluidStack fluidInput) {
        return index.find(fluidInput, r -> fluidInput.containsFluid(r.fluidInput));
    }

    @Override public int getMultipleProcessTicks() { return 0; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag("input", fluidInput.writeToNBT(new NBTTagCompound()));
        return nbt;
    }
}
