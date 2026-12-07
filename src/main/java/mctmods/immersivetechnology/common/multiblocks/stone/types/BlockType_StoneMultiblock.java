package mctmods.immersivetechnology.common.multiblocks.stone.types;

import mctmods.immersivetechnology.common.blocks.BlockITBase;

public enum BlockType_StoneMultiblock implements BlockITBase.IBlockEnum {
    ADVANCED_COKE_OVEN,
    ADVANCED_COKE_OVEN_SLAVE,
    COOLING_TOWER,
    COOLING_TOWER_SLAVE;

    @Override public boolean listForCreative() { return false; }
}
