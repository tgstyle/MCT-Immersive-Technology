package mctmods.immersivetechnology.core.util;

import com.immersiveconvergence.api.multiblock.blocks.env.IMultiblockContext;

public final class SyncFlag {
    private boolean changed;

    public void mark() { changed = true; }

    public void mark(Object ignored) { changed = true; }

    public void flush(IMultiblockContext<?> ctx, boolean alsoChanged) {
        if (changed || alsoChanged) {
            changed = false;
            ctx.markDirtyAndSync();
        }
    }

    public void flush(IMultiblockContext<?> ctx) { flush(ctx, false); }
}
