package mctmods.immersivetechnology.common.tileentities;

import mctmods.immersivetechnology.core.config.Config.ITConfig.Settings;
import mctmods.immersivetechnology.core.util.TranslationKey;

import com.immersiveconvergence.api.block.ICTileEntityOSD;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;

public abstract class TileEntityCommonOSD extends ICTileEntityOSD {
    abstract public TranslationKey text();

    @Override protected boolean perTick() { return Settings.per_tick_trash_cans; }

    @Override @Nonnull public String[] getOverlayText(@Nonnull EntityPlayer player, @Nonnull RayTraceResult mop, boolean hammer) {
        requestOverlaySync();
        return new String[]{ text().format(formattedAmount()) };
    }
}
