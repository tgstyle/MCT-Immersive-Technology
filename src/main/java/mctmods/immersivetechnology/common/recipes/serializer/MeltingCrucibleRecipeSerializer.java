package mctmods.immersivetechnology.common.recipes.serializer;

import mctmods.immersivetechnology.common.recipes.MeltingCrucibleRecipe;
import mctmods.immersivetechnology.core.registration.MultiblockRegistry;

import com.immersiveconvergence.api.crafting.ICRecipeSerializer;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import javax.annotation.Nonnull;
import malte0811.dualcodecs.DualMapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

public class MeltingCrucibleRecipeSerializer extends ICRecipeSerializer<MeltingCrucibleRecipe> {
    @Override public ItemStack getIcon() { return MultiblockRegistry.MELTING_CRUCIBLE.iconStack(); }

    @Override protected DualMapCodec<RegistryFriendlyByteBuf, MeltingCrucibleRecipe> codecs() {
        MapCodec<TagKey<Fluid>> inputTagCodec = ResourceLocation.CODEC
                .xmap(rl -> TagKey.create(Registries.FLUID, rl), TagKey::location)
                .fieldOf("inputTag");

        MapCodec<Integer> inputAmountCodec = Codec.INT.fieldOf("inputAmount");

        MapCodec<FluidStack> fluidOutputCodec = FluidStack.OPTIONAL_CODEC.optionalFieldOf("output", FluidStack.EMPTY);

        MapCodec<Integer> timeCodec = Codec.INT.fieldOf("time");
        MapCodec<Double> requiredTempCodec = Codec.DOUBLE.fieldOf("requiredTemp");

        MapCodec<MeltingCrucibleRecipe> mapCodec = RecordCodecBuilder.mapCodec(instance -> instance.group(
                inputTagCodec.forGetter(MeltingCrucibleRecipe::inputTag),
                inputAmountCodec.forGetter(MeltingCrucibleRecipe::inputAmount),
                fluidOutputCodec.forGetter(r -> java.util.Objects.requireNonNullElse(r.fluidOutput(), FluidStack.EMPTY)),
                timeCodec.forGetter(MeltingCrucibleRecipe::getBaseTime),
                requiredTempCodec.forGetter(r -> r.requiredTemp)
        ).apply(instance, (tag, amount, output, time, temp) -> {
            FluidStack out = output.isEmpty() ? null : output;
            return new MeltingCrucibleRecipe(tag, amount, out, time, temp);
        }));

        StreamCodec<RegistryFriendlyByteBuf, MeltingCrucibleRecipe> streamCodec = new StreamCodec<>() {
            @Override public @Nonnull MeltingCrucibleRecipe decode(@Nonnull RegistryFriendlyByteBuf buf) {
                TagKey<Fluid> inputTag = ResourceLocation.STREAM_CODEC.map(rl -> TagKey.create(Registries.FLUID, rl), TagKey::location).decode(buf);
                int inputAmount = buf.readVarInt();
                FluidStack fluidOutput = FluidStack.OPTIONAL_STREAM_CODEC.decode(buf);
                int time = buf.readVarInt();
                double requiredTemp = buf.readDouble();
                FluidStack out = fluidOutput.isEmpty() ? null : fluidOutput;
                return new MeltingCrucibleRecipe(inputTag, inputAmount, out, time, requiredTemp);
            }

            @Override public void encode(@Nonnull RegistryFriendlyByteBuf buf, MeltingCrucibleRecipe recipe) {
                ResourceLocation.STREAM_CODEC.map(rl -> TagKey.create(Registries.FLUID, rl), TagKey::location).encode(buf, recipe.inputTag());
                buf.writeVarInt(recipe.inputAmount());
                FluidStack out = java.util.Objects.requireNonNullElse(recipe.fluidOutput(), FluidStack.EMPTY);
                FluidStack.OPTIONAL_STREAM_CODEC.encode(buf, out);
                buf.writeVarInt(recipe.getBaseTime());
                buf.writeDouble(recipe.requiredTemp);
            }
        };
        return new DualMapCodec<>(mapCodec, streamCodec);
    }
}
