package mctmods.immersivetechnology.client.integration.jei.boiler;

import mctmods.immersivetechnology.common.recipes.BoilerLiquidRecipe;

import com.immersiveconvergence.client.integration.jei.ICMultiblockRecipeWrapper;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BoilerLiquidRecipeWrapper extends ICMultiblockRecipeWrapper {
	public BoilerLiquidRecipe recipe;

	public BoilerLiquidRecipeWrapper(BoilerLiquidRecipe recipe) {
		super(recipe);
		this.recipe = recipe;
	}

	@Override @SideOnly(Side.CLIENT) public void drawInfo(@Nonnull Minecraft minecraft, int recipeWidth, int recipeHeight, int mouseX, int mouseY) { BoilerHeatText.draw(minecraft, recipe.heatPerTick, recipe.targetHeat); }
}
