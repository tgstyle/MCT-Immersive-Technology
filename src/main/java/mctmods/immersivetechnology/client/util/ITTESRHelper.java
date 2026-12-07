package mctmods.immersivetechnology.client.util;

import mctmods.immersivetechnology.core.config.Config.ITConfig;

import com.immersiveconvergence.api.client.RenderUtils;

public final class ITTESRHelper {
    private static final double BASE_RENDER_DISTANCE = 64;

    private ITTESRHelper() {}

    public static boolean outOfRenderRange(double x, double y, double z) { return RenderUtils.outOfRenderRange(x, y, z, BASE_RENDER_DISTANCE * ITConfig.Client.render.multiblockSpecialRenderDistanceModifier); }
}
