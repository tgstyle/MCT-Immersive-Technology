package mctmods.immersivetechnology.common.multiblocks.metal.types;

import mctmods.immersivetechnology.common.blocks.BlockITBase;

public enum BlockType_MetalMultiblock2 implements BlockITBase.IBlockEnum {
    BOILER_SOLID,
    BOILER_SOLID_SLAVE;

    @Override public boolean listForCreative() { return false; }
}
