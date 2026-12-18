package mctmods.immersivetechnology.client.integration.jei.meltingcrucible;

import mctmods.immersivetechnology.client.integration.jei.HeatText;
import mctmods.immersivetechnology.common.recipes.MeltingCrucibleRecipe;

import com.immersiveconvergence.client.integration.jei.ICMultiblockRecipeWrapper;
import com.immersiveconvergence.client.integration.jei.ICTimeText;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class MeltingCrucibleRecipeWrapper extends ICMultiblockRecipeWrapper {
	private static final int PANEL_CENTER = 89;

	public MeltingCrucibleRecipe recipe;

	public MeltingCrucibleRecipeWrapper(MeltingCrucibleRecipe recipe) {
		super(recipe);
		this.recipe = recipe;
	}

	@Override @SideOnly(Side.CLIENT) public void drawInfo(@Nonnull Minecraft minecraft, int recipeWidth, int recipeHeight, int mouseX, int mouseY) {
		ICTimeText.drawTimeText(minecraft, recipe.getTotalProcessTime(), 59, 8);
		HeatText.drawHeatLevel(minecraft, recipe.requiredTemp, PANEL_CENTER, 19);
	}
}
