package mctmods.immersivetechnology.common.recipes.serializer;

import mctmods.immersivetechnology.common.recipes.MeltingCrucibleRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;

import com.google.gson.JsonObject;
import com.immersiveconvergence.api.crafting.ICFluidTagInput;
import com.immersiveconvergence.api.crafting.ICRecipeSerializer;
import com.immersiveconvergence.api.util.ICUtils;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.fluids.FluidStack;

public class MeltingCrucibleRecipeSerializer extends ICRecipeSerializer<MeltingCrucibleRecipe> {
    @Override public ItemStack getIcon() { return MultiblockRegistry.SOLAR_MELTER.iconStack(); }

    @Override public MeltingCrucibleRecipe readFromJson(ResourceLocation recipeId, JsonObject json, ICondition.IContext iContext) {
        ICFluidTagInput input = ICFluidTagInput.deserialize(GsonHelper.getAsJsonObject(json, "input"));
        FluidStack fluidOutput = ICUtils.fluidStack(json, "output");
        int time = GsonHelper.getAsInt(json, "time");
        double requiredTemp = GsonHelper.getAsDouble(json, "requiredTemp");
        return new MeltingCrucibleRecipe(recipeId, input, fluidOutput, time, requiredTemp);
    }

    @Override @Nullable public MeltingCrucibleRecipe fromNetwork(@Nonnull ResourceLocation recipeId, @Nonnull FriendlyByteBuf buffer) {
        ICFluidTagInput input = ICFluidTagInput.read(buffer);
        FluidStack fluidOutput = buffer.readFluidStack();
        int time = buffer.readInt();
        double requiredTemp = buffer.readDouble();
        return new MeltingCrucibleRecipe(recipeId, input, fluidOutput, time, requiredTemp);
    }

    @Override public void toNetwork(@Nonnull FriendlyByteBuf buffer, @Nonnull MeltingCrucibleRecipe recipe) {
        recipe.input.write(buffer);
        buffer.writeFluidStack(recipe.fluidOutput);
        buffer.writeInt(recipe.getBaseTime());
        buffer.writeDouble(recipe.requiredTemp);
    }
}
