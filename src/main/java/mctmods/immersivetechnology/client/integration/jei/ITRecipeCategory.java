package mctmods.immersivetechnology.client.integration.jei;

import mctmods.immersivetechnology.ImmersiveTechnology;

import com.immersiveconvergence.api.jei.ICRecipeCategory;
import com.immersiveconvergence.api.jei.MultiblockIngredient;
import java.util.List;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraftforge.fluids.FluidStack;

public abstract class ITRecipeCategory<T, W extends IRecipeWrapper> extends ICRecipeCategory<T, W> {
	public ITRecipeCategory(String uniqueName, String localKey, IDrawable background, Class<T> recipeClass, MultiblockIngredient... displayStacks) { super("it", ImmersiveTechnology.NAME, uniqueName, localKey, background, recipeClass, (Object[]) displayStacks); }

	@SafeVarargs protected static int getMaxFluidAmount(List<List<FluidStack>>... fluidLists) {
		int max = 0;
		for (List<List<FluidStack>> fluidList : fluidLists) {
			for (List<FluidStack> stacks : fluidList) {
				for (FluidStack fluid : stacks) { if (fluid.amount > max) { max = fluid.amount; } }
			}
		}
		return max;
	}
}
