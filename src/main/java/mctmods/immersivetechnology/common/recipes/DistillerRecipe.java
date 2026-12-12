package mctmods.immersivetechnology.common.recipes;

import mctmods.immersivetechnology.common.util.ITFluidRecipeIndex;
import mctmods.immersivetechnology.common.util.ITRecipeList;

import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.immersiveconvergence.api.util.ICUtils;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;

public class DistillerRecipe extends ICRecipeBase {
    public static float energyModifier = 1;
    public static float timeModifier = 1;
    public float chance;
    public final FluidStack fluidOutput;
    public final FluidStack fluidInput;
    public final ItemStack itemOutput;

    public DistillerRecipe(FluidStack fluidOutput, FluidStack fluidInput, ItemStack itemOutput, int energy, int time, float chance) {
        this.fluidOutput = fluidOutput;
        this.fluidInput = fluidInput;
        this.itemOutput = itemOutput;
        this.totalProcessEnergy = (int) Math.floor(energy * energyModifier);
        this.totalProcessTime = (int) Math.floor(time * timeModifier);
        this.chance = chance;
        this.fluidInputList = Lists.newArrayList(this.fluidInput);
        this.fluidOutputList = Lists.newArrayList(this.fluidOutput);
        this.outputList = ICUtils.fromItems(this.itemOutput);
    }

    public static final ITRecipeList<DistillerRecipe> recipeList = new ITRecipeList<>();
    private static final ITFluidRecipeIndex<DistillerRecipe> index = new ITFluidRecipeIndex<>(recipeList, recipe -> recipe.fluidInput);

    public static DistillerRecipe addRecipe(FluidStack fluidOutput, FluidStack fluidInput, ItemStack itemOutput, int energy, int time, float chance) { return addRecipe(new DistillerRecipe(fluidOutput, fluidInput, itemOutput, energy, time, chance)); }

    public static DistillerRecipe addRecipe(DistillerRecipe recipe) {
        recipeList.add(recipe);
        return recipe;
    }

    public static void removeRecipe(FluidStack fluidInput) {
        recipeList.removeIf(recipe -> recipe != null && recipe.fluidInput.isFluidEqual(fluidInput));
    }

    public static DistillerRecipe findRecipe(FluidStack fluidInput) {
        return index.find(fluidInput, r -> fluidInput.containsFluid(r.fluidInput));
    }

    @Override public int getMultipleProcessTicks() { return 0; }

    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setTag("input", fluidInput.writeToNBT(new NBTTagCompound()));
        return nbt;
    }

    public static DistillerRecipe loadFromNBT(NBTTagCompound nbt) {
        FluidStack fluidInput = FluidStack.loadFluidStackFromNBT(nbt.getCompoundTag("input"));
        return findRecipe(fluidInput);
    }

    @Override public NonNullList<ItemStack> getActualItemOutputs(TileEntity tile) {
        if (tile.getWorld().rand.nextFloat() <= chance) { return outputList; }
        else { return ICUtils.fromItems(); }
    }
}
