package mctmods.immersivetechnology.common.util;

import java.util.ArrayList;

public final class ITRecipeList<R> extends ArrayList<R> {
    private static final long serialVersionUID = 1L;

    public int version() { return modCount; }
}
