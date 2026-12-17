package mctmods.immersivetechnology.common.recipes.builder;

import mctmods.immersivetechnology.common.recipes.MeltingCrucibleRecipe;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

public class MeltingCrucibleRecipeBuilder implements RecipeBuilder {
    private TagKey<Fluid> inputTag;
    private int inputAmount;
    private FluidStack fluidOutput;
    private int time;
    private double requiredTemp;
    private final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    private MeltingCrucibleRecipeBuilder() {}

    public static MeltingCrucibleRecipeBuilder builder() { return new MeltingCrucibleRecipeBuilder(); }

    public MeltingCrucibleRecipeBuilder addInput(TagKey<Fluid> tag, int amount) {
        this.inputTag = tag;
        this.inputAmount = amount;
        return this;
    }

    public MeltingCrucibleRecipeBuilder addOutput(FluidStack output) {
        this.fluidOutput = output;
        return this;
    }

    public MeltingCrucibleRecipeBuilder setTime(int time) {
        this.time = time;
        return this;
    }

    public MeltingCrucibleRecipeBuilder setRequiredTemp(double temp) {
        this.requiredTemp = temp;
        return this;
    }

    @Override public @Nonnull MeltingCrucibleRecipeBuilder unlockedBy(@Nonnull String name, @Nonnull Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    @Override public @Nonnull MeltingCrucibleRecipeBuilder group(@Nullable String group) { return this; }

    @Override public @Nonnull Item getResult() { return Items.AIR; }

    @Override public void save(RecipeOutput output, @Nonnull ResourceLocation id) {
        Advancement.Builder advancement = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);
        this.criteria.forEach(advancement::addCriterion);

        MeltingCrucibleRecipe recipe = new MeltingCrucibleRecipe(
                this.inputTag, this.inputAmount, this.fluidOutput, this.time, this.requiredTemp);

        output.accept(id, recipe, advancement.build(id.withPrefix("recipes/")));
    }
}
