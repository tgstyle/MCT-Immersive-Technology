package mctmods.immersivetechnology.common.util;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public final class ITFluidRecipeIndex<R> {
    private final ITRecipeList<R> recipes;
    private final Function<R, FluidStack> keyOf;
    private final Map<Fluid, List<R>> buckets = new HashMap<>();
    private int builtVersion = -1;

    public ITFluidRecipeIndex(ITRecipeList<R> recipes, Function<R, FluidStack> keyOf) {
        this.recipes = recipes;
        this.keyOf = keyOf;
    }

    public R find(FluidStack input, Predicate<R> accepts) {
        if (input == null) { return null; }
        if (builtVersion != recipes.version()) { rebuild(); }
        List<R> bucket = buckets.get(input.getFluid());
        if (bucket == null) { return null; }
        R newest = bucket.get(bucket.size() - 1);
        if (accepts.test(newest)) { return newest; }
        for (R recipe : bucket) {
            if (accepts.test(recipe)) { return recipe; }
        }
        return null;
    }

    private void rebuild() {
        buckets.clear();
        for (R recipe : recipes) {
            FluidStack key = recipe == null ? null : keyOf.apply(recipe);
            if (key != null) { buckets.computeIfAbsent(key.getFluid(), fluid -> new ArrayList<>()).add(recipe); }
        }
        builtVersion = recipes.version();
    }
}
