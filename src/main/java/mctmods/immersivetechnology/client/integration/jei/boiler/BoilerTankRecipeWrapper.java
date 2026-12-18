package mctmods.immersivetechnology.client.integration.jei.boiler;

import mctmods.immersivetechnology.common.recipes.BoilerTankRecipe;
import mctmods.immersivetechnology.core.util.TranslationKey;

import com.immersiveconvergence.client.integration.jei.ICMultiblockRecipeWrapper;
import com.immersiveconvergence.client.integration.jei.ICTimeText;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BoilerTankRecipeWrapper extends ICMultiblockRecipeWrapper {
	public BoilerTankRecipe recipe;

	public BoilerTankRecipeWrapper(BoilerTankRecipe recipe) {
		super(recipe);
		this.recipe = recipe;
	}

	@Override @SideOnly(Side.CLIENT) public void drawInfo(@Nonnull Minecraft minecraft, int recipeWidth, int recipeHeight, int mouseX, int mouseY) {
		ICTimeText.drawTimeText(minecraft, recipe.getTotalProcessTime(), 10, 10);
		String text = TranslationKey.KEYWORD_HEAT_LEVEL.text() + ": " + (int)recipe.requiredHeat;
		minecraft.fontRenderer.drawString(text, (recipeWidth - minecraft.fontRenderer.getStringWidth(text)) / 2, recipeHeight - 9, 0x404040);
	}
}
