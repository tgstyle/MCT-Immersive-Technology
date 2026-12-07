package mctmods.immersivetechnology.common.util;

import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.ITContent;
import mctmods.immersivetechnology.common.tileentities.TileEntityITSlab;

import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@EventBusSubscriber(modid = ImmersiveTechnology.MODID) public class ITSlabConverter {
    @SubscribeEvent public static void chunkLoad(ChunkDataEvent.Load event) {
        Chunk chunk = event.getChunk();
        if (chunk.getWorld().isRemote) { return; }
        ResourceLocation id = TileEntity.getKey(TileEntityITSlab.class);
        NBTTagList tiles = event.getData().getCompoundTag("Level").getTagList("TileEntities", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < tiles.tagCount(); i++) {
            NBTTagCompound tag = tiles.getCompoundTagAt(i);
            if (!new ResourceLocation(tag.getString("id")).equals(id)) { continue; }
            chunk.markDirty();
            int half = tag.getInteger("slabType");
            if (half == 0) { continue; }
            BlockPos pos = new BlockPos(tag.getInteger("x"), tag.getInteger("y"), tag.getInteger("z"));
            IBlockState state = chunk.getBlockState(pos);
            if (state.getBlock() != ITContent.blockStoneDecorationSlabs.bottom) { continue; }
            int meta = state.getBlock().getMetaFromState(state);
            chunk.setBlockState(pos, (half == 1 ? ITContent.blockStoneDecorationSlabs.top : ITContent.blockStoneDecorationSlabs.doubleSlab).getStateFromMeta(meta));
        }
    }
}
