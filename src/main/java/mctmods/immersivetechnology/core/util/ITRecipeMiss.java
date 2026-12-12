package mctmods.immersivetechnology.core.util;

import com.immersiveconvergence.api.util.ICUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;

public final class ITRecipeMiss {
    private static final int MAX_KEYS = 4;
    private final List<ItemStack> items = new ArrayList<>();
    private final List<FluidStack[]> fluids = new ArrayList<>();
    private long clearedAt;

    public <R> R find(Level level, ItemStack input, Function<ItemStack, R> finder) {
        if (input.isEmpty()) { return finder.apply(input); }
        expire(level);
        for (ItemStack missed : items) {
            if (sameItem(missed, input)) { return null; }
        }
        R recipe = finder.apply(input);
        if (recipe == null) {
            if (items.size() >= MAX_KEYS) { items.remove(0); }
            items.add(input.copy());
        }
        return recipe;
    }

    public <R> R find(Level level, FluidStack input, Function<FluidStack, R> finder) { return find(level, input, FluidStack.EMPTY, (first, second) -> finder.apply(first)); }

    public <R> R find(Level level, FluidStack first, FluidStack second, BiFunction<FluidStack, FluidStack, R> finder) {
        if (first.isEmpty()) { return finder.apply(first, second); }
        expire(level);
        for (FluidStack[] missed : fluids) {
            if (sameFluid(missed[0], first) && sameFluid(missed[1], second)) { return null; }
        }
        R recipe = finder.apply(first, second);
        if (recipe == null) {
            if (fluids.size() >= MAX_KEYS) { fluids.remove(0); }
            fluids.add(new FluidStack[] {first.copy(), second.copy()});
        }
        return recipe;
    }

    public void clear() { items.clear(); fluids.clear(); }

    private void expire(Level level) {
        long now = level.getGameTime();
        if (now - clearedAt >= ICUtils.RECIPE_MEMO_TICKS || now < clearedAt) {
            items.clear();
            fluids.clear();
            clearedAt = now;
        }
    }

    private static boolean sameItem(ItemStack a, ItemStack b) { return a.getCount() == b.getCount() && ItemStack.isSameItemSameTags(a, b); }

    private static boolean sameFluid(FluidStack a, FluidStack b) { return a.getAmount() == b.getAmount() && a.isFluidEqual(b); }
}
