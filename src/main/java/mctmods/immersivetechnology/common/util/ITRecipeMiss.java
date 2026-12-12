package mctmods.immersivetechnology.common.util;

import com.immersiveconvergence.api.util.ICUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public final class ITRecipeMiss {
    private static final int MAX_KEYS = 4;
    private final List<ItemStack> items = new ArrayList<>();
    private final List<FluidStack[]> fluids = new ArrayList<>();
    private long clearedAt;

    public <R> R find(World world, ItemStack input, Function<ItemStack, R> finder) {
        if (input.isEmpty()) { return finder.apply(input); }
        expire(world);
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

    public <R> R find(World world, FluidStack input, Function<FluidStack, R> finder) { return find(world, input, null, (first, second) -> finder.apply(first)); }

    public <R> R find(World world, FluidStack first, FluidStack second, BiFunction<FluidStack, FluidStack, R> finder) {
        if (first == null) { return finder.apply(null, second); }
        expire(world);
        for (FluidStack[] missed : fluids) {
            if (sameFluid(missed[0], first) && sameFluid(missed[1], second)) { return null; }
        }
        R recipe = finder.apply(first, second);
        if (recipe == null) {
            if (fluids.size() >= MAX_KEYS) { fluids.remove(0); }
            fluids.add(new FluidStack[] {first.copy(), second == null ? null : second.copy()});
        }
        return recipe;
    }

    private void expire(World world) {
        long now = world.getTotalWorldTime();
        if (now - clearedAt >= ICUtils.RECIPE_MEMO_TICKS || now < clearedAt) {
            items.clear();
            fluids.clear();
            clearedAt = now;
        }
    }

    private static boolean sameItem(ItemStack a, ItemStack b) { return a.getCount() == b.getCount() && ItemStack.areItemsEqual(a, b) && ItemStack.areItemStackTagsEqual(a, b); }

    private static boolean sameFluid(FluidStack a, FluidStack b) {
        if (a == null || b == null) { return a == b; }
        return a.amount == b.amount && a.isFluidEqual(b);
    }
}
