package mctmods.immersivetechnology.core.util;

import com.immersiveconvergence.api.util.ICUtils;
import com.immersiveconvergence.api.util.RecipeCache;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public final class ITRecipeMiss {
    private static final int MAX_KEYS = 4;
    private final List<ItemStack> items = new ArrayList<>();
    private final List<FluidStack[]> fluids = new ArrayList<>();
    private long clearedAt;

    public <R> R find(Level level, ItemStack input, BiFunction<Level, ItemStack, R> finder) {
        if (input.isEmpty()) { return finder.apply(level, input); }
        expire(level);
        for (ItemStack missed : items) {
            if (sameItem(missed, input)) { return null; }
        }
        R recipe = finder.apply(level, input);
        if (recipe == null) {
            if (items.size() >= MAX_KEYS) { items.removeFirst(); }
            items.add(input.copy());
        }
        return recipe;
    }

    public <R> R find(Level level, FluidStack input, BiFunction<Level, FluidStack, R> finder) {
        if (input.isEmpty()) { return finder.apply(level, input); }
        expire(level);
        if (missed(input, FluidStack.EMPTY)) { return null; }
        R recipe = finder.apply(level, input);
        if (recipe == null) { remember(input, FluidStack.EMPTY); }
        return recipe;
    }

    public <R> R find(Level level, FluidStack first, FluidStack second, RecipeCache.TriFunction<Level, FluidStack, FluidStack, R> finder) {
        if (first.isEmpty() && second.isEmpty()) { return finder.apply(level, first, second); }
        expire(level);
        if (missed(first, second)) { return null; }
        R recipe = finder.apply(level, first, second);
        if (recipe == null) { remember(first, second); }
        return recipe;
    }

    private boolean missed(FluidStack first, FluidStack second) {
        for (FluidStack[] key : fluids) {
            if (sameFluid(key[0], first) && sameFluid(key[1], second)) { return true; }
        }
        return false;
    }

    private void remember(FluidStack first, FluidStack second) {
        if (fluids.size() >= MAX_KEYS) { fluids.removeFirst(); }
        fluids.add(new FluidStack[] {first.copy(), second.copy()});
    }

    private void expire(Level level) {
        long now = level.getGameTime();
        if (now - clearedAt >= ICUtils.RECIPE_MEMO_TICKS || now < clearedAt) {
            items.clear();
            fluids.clear();
            clearedAt = now;
        }
    }

    public void clear() { items.clear(); fluids.clear(); }

    private static boolean sameItem(ItemStack a, ItemStack b) { return a.getCount() == b.getCount() && ItemStack.isSameItemSameComponents(a, b); }

    private static boolean sameFluid(FluidStack a, FluidStack b) { return a.getAmount() == b.getAmount() && FluidStack.isSameFluidSameComponents(a, b); }
}
