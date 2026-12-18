package mctmods.immersivetechnology.client.integration.jei.solartower;

import mctmods.immersivetechnology.common.recipes.SolarTowerRecipe;
import mctmods.immersivetechnology.core.config.Config.ITConfig.Multiblocks;
import mctmods.immersivetechnology.core.util.TranslationKey;

import com.immersiveconvergence.api.crafting.ICRecipeBase;
import com.immersiveconvergence.client.integration.jei.ICMultiblockRecipeWrapper;
import com.immersiveconvergence.client.integration.jei.ICTimeText;
import java.text.DecimalFormat;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.ITickTimer;
import net.minecraft.client.Minecraft;

public class SolarTowerRecipeWrapper extends ICMultiblockRecipeWrapper {
	public ITickTimer timer;
	private final ICRecipeBase recipe;
	private static float speedMult() { return Multiblocks.solarTower.solarTower_speed_multiplier; }
	private static final DecimalFormat format = new DecimalFormat("#.####");

	public SolarTowerRecipeWrapper(ICRecipeBase recipe) {
		super(recipe);
		this.recipe = recipe;
	}

	@Override public void drawInfo(@Nonnull Minecraft minecraft, int recipeWidth, int recipeHeight, int mouseX, int mouseY) {
		float time = recipe.getTotalProcessTime() / (speedMult() * (timer.getValue() + 1));
		ICTimeText.drawTimeText(minecraft, time, format, 21, 10);
		String text = TranslationKey.KEYWORD_HEAT_LEVEL.text() + ": " + (int)((SolarTowerRecipe)recipe).requiredTemp;
		int left = (recipeWidth - minecraft.fontRenderer.getStringWidth(text)) / 2;
		minecraft.fontRenderer.drawString(text, left, 80, 0x8B8B8B, true);
	}
}
