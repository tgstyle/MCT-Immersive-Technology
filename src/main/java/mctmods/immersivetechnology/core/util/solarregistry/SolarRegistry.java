package mctmods.immersivetechnology.core.util.solarregistry;

import mctmods.immersivetechnology.common.tileentities.solarreflector.TileEntitySolarReflectorMaster;
import mctmods.immersivetechnology.common.tileentities.solarreflector.TileEntitySolarReflectorSlave;
import mctmods.immersivetechnology.core.config.Config;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

public class SolarRegistry {
    public static int solarMaxRange() { return Config.ITConfig.Multiblocks.solarReflector.solarReflector_maxRange; }

    @Nullable public static TileEntitySolarReflectorMaster getReflectorMaster(World world, BlockPos pos) {
        if (!world.isBlockLoaded(pos)) { return null; }
        TileEntity tile = world.getTileEntity(pos);
        if (!(tile instanceof TileEntitySolarReflectorSlave)) { return null; }
        TileEntitySolarReflectorSlave slave = (TileEntitySolarReflectorSlave)tile;
        return world.isBlockLoaded(pos.add(-slave.offset[0], -slave.offset[1], -slave.offset[2])) ? slave.master() : null;
    }

    public static class RegisterResult {
        public boolean success = false;
        public boolean vertical = false;
        public int requiredMove = 0;
    }

    public static SolarRegistryData getData(World world) {
        MapStorage storage = world.getMapStorage();
        if (storage == null) { throw new RuntimeException("MapStorage is null"); }
        WorldSavedData wsd = storage.getOrLoadData(SolarRegistryData.class, "it_solar_registry");
        SolarRegistryData instance;
        if (wsd instanceof SolarRegistryData) { instance = (SolarRegistryData) wsd; }
        else {
            instance = new SolarRegistryData("it_solar_registry");
            storage.setData("it_solar_registry", instance);
        }
        return instance;
    }

    public static synchronized RegisterResult canRegisterTower(World world, BlockPos base) {
        RegisterResult result = new RegisterResult();
        if (world.isRemote) { return result; }
        SolarRegistryData data = getData(world);
        int y = base.getY();
        Set<BlockPos> towersAtY = data.towerBasesByY.computeIfAbsent(y, k -> new HashSet<>());
        if (towersAtY.contains(base)) { result.success = true; return result; }
        boolean verticalFail = false;
        double minDist = Double.MAX_VALUE;
        boolean overlapFail = false;
        for (Set<BlockPos> set : data.towerBasesByY.values()) for (BlockPos existing : set) {
            int dx = base.getX() - existing.getX();
            int dy = base.getY() - existing.getY();
            int dz = base.getZ() - existing.getZ();
            double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
            minDist = Math.min(minDist, dist);
            if (dx == 0 && dz == 0) { verticalFail = true; }
            else if (dist < solarMaxRange() * 2) { overlapFail = true; }
        }
        if (verticalFail) { result.vertical = true; return result; }
        if (overlapFail) {
            result.requiredMove = (int) Math.ceil(solarMaxRange() * 2 - minDist) + 1;
            return result;
        }
        result.success = true;
        return result;
    }

    public static synchronized RegisterResult registerTower(World world, BlockPos base) {
        RegisterResult result = canRegisterTower(world, base);
        if (!result.success) { return result; }
        SolarRegistryData data = getData(world);
        int y = base.getY();
        data.towerBasesByY.computeIfAbsent(y, k -> new HashSet<>()).add(base);
        data.markDirty();
        return result;
    }

    public static synchronized void unregisterTower(World world, BlockPos base) {
        if (world.isRemote) { return; }
        SolarRegistryData data = getData(world);
        int y = base.getY();
        if (data.towerBasesByY.containsKey(y)) {
            data.towerBasesByY.get(y).remove(base);
            if (data.towerBasesByY.get(y).isEmpty()) { data.towerBasesByY.remove(y); }
            data.markDirty();
        }
    }

    public static synchronized void registerReflector(World world, BlockPos poi) {
        if (world.isRemote) { return; }
        SolarRegistryData data = getData(world);
        int y = poi.getY();
        data.reflectorPOIsByY.computeIfAbsent(y, k -> new HashSet<>()).add(poi);
        data.untakenReflectors.add(poi);
        data.markDirty();
    }

    public static synchronized void unregisterReflector(World world, BlockPos poi) {
        if (world.isRemote) { return; }
        SolarRegistryData data = getData(world);
        int y = poi.getY();
        if (data.reflectorPOIsByY.containsKey(y)) {
            data.reflectorPOIsByY.get(y).remove(poi);
            if (data.reflectorPOIsByY.get(y).isEmpty()) { data.reflectorPOIsByY.remove(y); }
            data.untakenReflectors.remove(poi);
            data.markDirty();
        }
    }

    public static synchronized void notifyTaken(World world, BlockPos poi, boolean taken) {
        if (world.isRemote) { return; }
        SolarRegistryData data = getData(world);
        boolean changed;
        if (taken) { changed = data.untakenReflectors.remove(poi); }
        else { changed = data.untakenReflectors.add(poi); }
        if (changed) { data.markDirty(); }
    }

    public static synchronized Set<BlockPos> getReflectorsInRange(World world, BlockPos base, int min, int max) {
        SolarRegistryData data = getData(world);
        int y = base.getY();
        Set<BlockPos> inRange = new HashSet<>();
        double minSq = min * min;
        double maxSq = max * max;
        Set<BlockPos> set = data.reflectorPOIsByY.getOrDefault(y, new HashSet<>());
        for (BlockPos p : set) {
            double dsq = base.distanceSq(p);
            if (dsq >= minSq && dsq <= maxSq) { inRange.add(p); }
        }
        return inRange;
    }
}
