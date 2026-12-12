package mctmods.immersivetechnology.common.recipes;

import mctmods.immersivetechnology.common.util.ITFluidRecipeIndex;
import mctmods.immersivetechnology.common.util.ITRecipeList;

import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import java.util.function.Predicate;

public class CoolingTowerRecipe extends ICRecipeBase {
    public static float timeModifier = 1;
    public final FluidStack fluidOutput0;
    public final FluidStack fluidOutput1;
    public final FluidStack fluidOutput2;
    public final FluidStack fluidInput0;
    public final FluidStack fluidInput1;

    public CoolingTowerRecipe(FluidStack fluidOutput0, FluidStack fluidOutput1, FluidStack fluidOutput2, FluidStack fluidInput0, FluidStack fluidInput1, int time) {
        this.fluidOutput0 = fluidOutput0;
        this.fluidOutput1 = fluidOutput1;
        this.fluidOutput2 = fluidOutput2;
        this.fluidInput0 = fluidInput0;
        this.fluidInput1 = fluidInput1;
        this.totalProcessTime = (int) Math.floor(time * timeModifier);

        this.fluidInputList = Lists.newArrayList();
        if (fluidInput0 != null) { this.fluidInputList.add(fluidInput0); }
        if (fluidInput1 != null) { this.fluidInputList.add(fluidInput1); }

        this.fluidOutputList = Lists.newArrayList(fluidOutput0);
        if (fluidOutput1 != null) { this.fluidOutputList.add(fluidOutput1); }
        if (fluidOutput2 != null) { this.fluidOutputList.add(fluidOutput2); }
    }

    public static final ITRecipeList<CoolingTowerRecipe> recipeList = new ITRecipeList<>();
    private static final ITFluidRecipeIndex<CoolingTowerRecipe> index = new ITFluidRecipeIndex<>(recipeList, recipe -> recipe.fluidInput0);

    public static CoolingTowerRecipe addRecipe(FluidStack fluidOutput0, FluidStack fluidOutput1, FluidStack fluidOutput2, FluidStack fluidInput0, FluidStack fluidInput1, int time) { return addRecipe(new CoolingTowerRecipe(fluidOutput0, fluidOutput1, fluidOutput2, fluidInput0, fluidInput1, time)); }

    public static CoolingTowerRecipe addRecipe(CoolingTowerRecipe recipe) {
        recipeList.add(recipe);
        return recipe;
    }

    public static void removeRecipe(FluidStack fluidInput0, FluidStack fluidInput1) {
        Predicate<CoolingTowerRecipe> matches = recipe -> recipe != null &&
                recipe.fluidInput0.isFluidEqual(fluidInput0) &&
                (fluidInput1 == null || (recipe.fluidInput1 != null && recipe.fluidInput1.isFluidEqual(fluidInput1)));
        recipeList.removeIf(matches);
    }

    public static CoolingTowerRecipe findRecipe(FluidStack fluidInput0, FluidStack fluidInput1) {
        if (fluidInput0 == null || fluidInput1 == null) { return null; }
        return index.find(fluidInput0, r -> fluidInput0.containsFluid(r.fluidInput0) && r.fluidInput1 != null && fluidInput1.containsFluid(r.fluidInput1));
    }

    @Override public int getMultipleProcessTicks() { return 0; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag("input0", fluidInput0.writeToNBT(new NBTTagCompound()));
        nbt.setTag("input1", fluidInput1.writeToNBT(new NBTTagCompound()));
        return nbt;
    }

    public static CoolingTowerRecipe loadFromNBT(NBTTagCompound nbt) {
        FluidStack fluidInput0 = FluidStack.loadFluidStackFromNBT(nbt.getCompoundTag("input0"));
        FluidStack fluidInput1 = FluidStack.loadFluidStackFromNBT(nbt.getCompoundTag("input1"));
        return findRecipe(fluidInput0, fluidInput1);
    }
}
