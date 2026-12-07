package mctmods.immersivetechnology.common.blocks.metal.types;

import mctmods.immersivetechnology.common.blocks.BlockITBase;

public enum BlockType_MetalDevice implements BlockITBase.IBlockEnum {
    ADVANCED_COKE_OVEN_BASEHEATER,
    ROTOR_CREATIVE,
    HEAT_CREATIVE;

    @Override public boolean listForCreative() { return this == ADVANCED_COKE_OVEN_BASEHEATER; }
}
