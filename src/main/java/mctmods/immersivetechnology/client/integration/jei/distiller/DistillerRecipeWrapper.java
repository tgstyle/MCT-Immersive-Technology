package mctmods.immersivetechnology.client.integration.jei.distiller;

import mctmods.immersivetechnology.common.recipes.DistillerRecipe;

import com.immersiveconvergence.client.integration.jei.ICMultiblockRecipeWrapper;
import com.immersiveconvergence.client.integration.jei.ICTimeText;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class DistillerRecipeWrapper extends ICMultiblockRecipeWrapper {
	public DistillerRecipe recipe;

	public DistillerRecipeWrapper(DistillerRecipe recipe) {
		super(recipe);
		this.recipe = recipe;
	}

	@Override @SideOnly(Side.CLIENT) public void drawInfo(@Nonnull Minecraft minecraft, int recipeWidth, int recipeHeight, int mouseX, int mouseY) { ICTimeText.drawTimeText(minecraft, recipe.getTotalProcessTime(), 125, 25); }
}
