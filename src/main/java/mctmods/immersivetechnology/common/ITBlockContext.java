package mctmods.immersivetechnology.common;

import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.core.registration.ITCreativeTab;
import mctmods.immersivetechnology.core.util.ITLogger;

import com.immersiveconvergence.api.block.BlockContext;
import com.immersiveconvergence.api.gui.ICGuiUtils;

public class ITBlockContext {
    public static final BlockContext CONTEXT = new BlockContext(ImmersiveTechnology.MODID, ITCreativeTab.tab, ITContent.registeredITBlocks, ITContent.registeredITItems, ITLogger.logger, ICGuiUtils.opener(() -> ImmersiveTechnology.instance));
}
