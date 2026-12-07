package mctmods.immersivetechnology.core.integration.top;

import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.multiblocks.metal.process.RadiatorProcess;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilerliquid.TileEntityBoilerLiquidMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilerliquid.TileEntityBoilerLiquidSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilersolid.TileEntityBoilerSolidMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilersolid.TileEntityBoilerSolidSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilertank.TileEntityBoilerTankMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilertank.TileEntityBoilerTankSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.distiller.TileEntityDistillerMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.distiller.TileEntityDistillerSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.electrolyticcruciblebattery.TileEntityElectrolyticCrucibleBatteryMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.electrolyticcruciblebattery.TileEntityElectrolyticCrucibleBatterySlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.gasturbine.TileEntityGasTurbineMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.gasturbine.TileEntityGasTurbineSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.heatexchanger.TileEntityHeatExchangerMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.heatexchanger.TileEntityHeatExchangerSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.highpressuresteamturbine.TileEntityHighPressureSteamTurbineMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.highpressuresteamturbine.TileEntityHighPressureSteamTurbineSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.meltingcrucible.TileEntityMeltingCrucibleMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.meltingcrucible.TileEntityMeltingCrucibleSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.radiator.TileEntityRadiatorMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.radiator.TileEntityRadiatorSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarmelter.TileEntitySolarMelterMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarmelter.TileEntitySolarMelterSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solartower.TileEntitySolarTowerMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solartower.TileEntitySolarTowerSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steamturbine.TileEntitySteamTurbineMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steamturbine.TileEntitySteamTurbineSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steelsheetmetaltank.TileEntitySteelSheetmetalTankMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steelsheetmetaltank.TileEntitySteelSheetmetalTankSlave;
import mctmods.immersivetechnology.common.multiblocks.stone.process.CoolingTowerProcess;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.advancedcokeoven.TileEntityAdvancedCokeOvenMaster;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.advancedcokeoven.TileEntityAdvancedCokeOvenSlave;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.coolingtower.TileEntityCoolingTowerMaster;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.coolingtower.TileEntityCoolingTowerSlave;
import mctmods.immersivetechnology.common.recipes.ElectrolyticCrucibleBatteryRecipe;
import mctmods.immersivetechnology.core.integration.ITCompatModule;

import mcjty.theoneprobe.api.*;
import com.immersiveconvergence.ImmersiveConvergence;
import com.immersiveconvergence.api.ICLib;
import com.immersiveconvergence.api.capability.IMechanicalEnergyConsumer;
import com.immersiveconvergence.api.capability.IMechanicalEnergyProvider;
import com.immersiveconvergence.api.multiblock.TileEntityTemplateMultiblock;
import com.immersiveconvergence.core.config.ICCommonConfig;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.function.Function;
import javax.annotation.Nullable;

public class OneProbeHelper extends ITCompatModule implements Function<ITheOneProbe, Void> {
    private static int maxSpeed() { return ICCommonConfig.mechanical.maxRpm; }

    @Override public void preInit() { FMLInterModComms.sendFunctionMessage("theoneprobe", "getTheOneProbe", this.getClass().getName()); }

    @Override public void init() { }

    @Override public void postInit() { }

    @Override @Nullable public Void apply(@Nullable ITheOneProbe input) {
        assert input != null;
        input.registerProvider(new MechanicalEnergyProvider());
        input.registerProvider(new AdvancedCokeOvenProvider());
        input.registerProvider(new BoilerTankProvider());
        input.registerProvider(new BoilerLiquidProvider());
        input.registerProvider(new BoilerSolidProvider());
        input.registerProvider(new CoolingTowerProvider());
        input.registerProvider(new DistillerProvider());
        input.registerProvider(new ElectrolyticCrucibleBatteryProvider());
        input.registerProvider(new GasTurbineProvider());
        input.registerProvider(new HeatExchangerProvider());
        input.registerProvider(new HighPressureSteamTurbineProvider());
        input.registerProvider(new MeltingCrucibleProvider());
        input.registerProvider(new RadiatorProvider());
        input.registerProvider(new SolarMelterProvider());
        input.registerProvider(new SolarTowerProvider());
        input.registerProvider(new SteamTurbineProvider());
        input.registerProvider(new SteelSheetmetalTankProvider());
        return null;
    }

    private static void addFluidTankDisplay(IProbeInfo probeInfo, FluidTank tank) {
        FluidStack fluid = tank.getFluid();
        int amount = fluid != null ? fluid.amount : 0;
        String fluidName = fluid != null ? fluid.getLocalizedName() : "Empty";
        int color = getFluidColor(fluid);
        probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER).spacing(2))
                .progress(amount, tank.getCapacity(), probeInfo.defaultProgressStyle().suffix(" mB").numberFormat(NumberFormat.COMPACT).filledColor(color).alternateFilledColor(color).backgroundColor(0xff000000).borderColor(0xffffffff))
                .text(fluidName);
    }

    private static void addEnergyDisplay(IProbeInfo probeInfo, int stored, int max) {
        probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER).spacing(2))
                .progress(stored, max, probeInfo.defaultProgressStyle().suffix(" IF").filledColor(ICLib.COLOUR_I_ImmersiveOrange).alternateFilledColor(0xff994f20).borderColor(ICLib.COLOUR_I_ImmersiveOrangeShadow).numberFormat(NumberFormat.COMPACT));
    }

    private static void addRPMDisplay(IProbeInfo probeInfo, int speed, int max) {
        probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER).spacing(2))
                .progress(speed, max <= 0 ? maxSpeed() : max, probeInfo.defaultProgressStyle().numberFormat(NumberFormat.FULL).suffix(" RPM"));
    }

    private static void addProcessPercent(IProbeInfo probeInfo, int percent) {
        probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER).spacing(2))
                .progress(percent, 100, probeInfo.defaultProgressStyle().numberFormat(NumberFormat.FULL).suffix("%"));
    }

    private static void addFuelEmpty(IProbeInfo probeInfo) { probeInfo.text(TextFormatting.GRAY + "{*gui.immersivetech.fuel_empty*}"); }

    private static void addTemperatureRaw(IProbeInfo probeInfo, double heatLevel, double workingLevel) {
        int current = (int)heatLevel;
        int max = (int)workingLevel;
        probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER).spacing(2))
                .progress(current, max, probeInfo.defaultProgressStyle()
                        .suffix(" °C")
                        .filledColor(0xffcc0000)
                        .alternateFilledColor(0xffcc0000)
                        .borderColor(0xffff6666)
                        .numberFormat(NumberFormat.FULL));
    }

    public static class MechanicalEnergyProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "MechanicalEnergyInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            if (te instanceof TileEntityTemplateMultiblock<?, ?, ?>) {
                TileEntityTemplateMultiblock<?, ?, ?> part = (TileEntityTemplateMultiblock<?, ?, ?>)te;
                TileEntity master = part.master();
                if (master instanceof IMechanicalEnergyProvider) {
                    IMechanicalEnergyProvider mechanical = (IMechanicalEnergyProvider)master;
                    addRPMDisplay(probeInfo, mechanical.getSpeed(), mechanical.getMaxSpeed());
                }
                else if (master instanceof IMechanicalEnergyConsumer) {
                    IMechanicalEnergyConsumer mechanical = (IMechanicalEnergyConsumer)master;
                    addRPMDisplay(probeInfo, mechanical.getSpeed(), mechanical.getEffectiveMaxSpeed());
                }
            }
        }
    }

    public static class AdvancedCokeOvenProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "AdvancedCokeOvenInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityAdvancedCokeOvenMaster master;
            if (te instanceof TileEntityAdvancedCokeOvenMaster) { master = (TileEntityAdvancedCokeOvenMaster)te; }
            else if (te instanceof TileEntityAdvancedCokeOvenSlave) {
                master = ((TileEntityAdvancedCokeOvenSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            addFluidTankDisplay(probeInfo, master.tank);
            int currentProg = master.processTimeMax > 0 ? (master.processTimeMax - master.processTimeRemaining) * 100 / master.processTimeMax : 0;
            addProcessPercent(probeInfo, currentProg);
        }
    }

    public static class BoilerTankProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "BoilerTankInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityBoilerTankMaster master;
            if (te instanceof TileEntityBoilerTankMaster) { master = (TileEntityBoilerTankMaster)te; }
            else if (te instanceof TileEntityBoilerTankSlave) {
                master = ((TileEntityBoilerTankSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            addTemperatureRaw(probeInfo, master.heatLevel, master.workingHeatLevel);
            int currentProg = master.processTimeMax > 0 ? (master.processTimeMax - master.processTimeRemaining) * 100 / master.processTimeMax : 0;
            addProcessPercent(probeInfo, currentProg);
        }
    }

    public static class BoilerLiquidProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "BoilerLiquidInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityBoilerLiquidMaster master;
            if (te instanceof TileEntityBoilerLiquidMaster) { master = (TileEntityBoilerLiquidMaster)te; }
            else if (te instanceof TileEntityBoilerLiquidSlave) {
                master = ((TileEntityBoilerLiquidSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            addTemperatureRaw(probeInfo, master.heatLevel, master.workingHeatLevel);
            if (master.tanks[0].getFluidAmount() <= 0) { addFuelEmpty(probeInfo); }
        }
    }

    public static class BoilerSolidProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "BoilerSolidInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityBoilerSolidMaster master;
            if (te instanceof TileEntityBoilerSolidMaster) { master = (TileEntityBoilerSolidMaster)te; }
            else if (te instanceof TileEntityBoilerSolidSlave) {
                master = ((TileEntityBoilerSolidSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            addTemperatureRaw(probeInfo, master.heatLevel, master.workingHeatLevel);
            addProcessPercent(probeInfo, master.totalBurnTime > 0 ? (master.totalBurnTime - master.burnRemaining) * 100 / master.totalBurnTime : 0);
            if (master.inventory.get(0).isEmpty()) { addFuelEmpty(probeInfo); }
        }
    }

    public static class CoolingTowerProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "CoolingTowerInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityCoolingTowerMaster master;
            if (te instanceof TileEntityCoolingTowerMaster) { master = (TileEntityCoolingTowerMaster)te; }
            else if (te instanceof TileEntityCoolingTowerSlave) {
                master = ((TileEntityCoolingTowerSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            int[] coolingPercents = new int[master.getProcessQueueMaxLength()];
            for (int i = 0; i < master.processQueue.size() && i < coolingPercents.length; i++) {
                CoolingTowerProcess process = master.processQueue.get(i);
                int total = process.getTotalProcessTime();
                coolingPercents[i] = total > 0 ? process.getTicksProcessed() * 100 / total : 0;
            }
            for (int percent : coolingPercents) { addProcessPercent(probeInfo, percent); }
        }
    }

    public static class DistillerProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "DistillerInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityDistillerMaster master;
            if (te instanceof TileEntityDistillerMaster) { master = (TileEntityDistillerMaster)te; }
            else if (te instanceof TileEntityDistillerSlave) {
                master = ((TileEntityDistillerSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            int currentProg = master.processTimeMax > 0 ? (master.processTimeMax - master.processTimeRemaining) * 100 / master.processTimeMax : 0;
            addProcessPercent(probeInfo, currentProg);
        }
    }

    public static class ElectrolyticCrucibleBatteryProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "ElectrolyticCrucibleBatteryInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityElectrolyticCrucibleBatteryMaster master;
            if (te instanceof TileEntityElectrolyticCrucibleBatteryMaster) { master = (TileEntityElectrolyticCrucibleBatteryMaster)te; }
            else if (te instanceof TileEntityElectrolyticCrucibleBatterySlave) {
                master = ((TileEntityElectrolyticCrucibleBatterySlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            int[] batteryPercents = new int[master.getProcessQueueMaxLength()];
            for (int i = 0; i < master.processQueue.size() && i < batteryPercents.length; i++) {
                TileEntityTemplateMultiblock.MultiblockProcess<ElectrolyticCrucibleBatteryRecipe> process = master.processQueue.get(i);
                batteryPercents[i] = process.maxTicks > 0 ? process.processTick * 100 / process.maxTicks : 0;
            }
            for (int percent : batteryPercents) { addProcessPercent(probeInfo, percent); }
        }
    }

    public static class GasTurbineProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "GasTurbineInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityGasTurbineMaster master;
            if (te instanceof TileEntityGasTurbineMaster) { master = (TileEntityGasTurbineMaster)te; }
            else if (te instanceof TileEntityGasTurbineSlave) {
                master = ((TileEntityGasTurbineSlave)te).master();
                if (master == null) { return; }
            }
            else return;

            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }

            addEnergyDisplay(probeInfo, master.starterStorage.getEnergyStored(), master.starterStorage.getMaxEnergyStored());
            addEnergyDisplay(probeInfo, master.sparkplugStorage.getEnergyStored(), master.sparkplugStorage.getMaxEnergyStored());
            if (master.tanks[0].getFluidAmount() <= 0) { addFuelEmpty(probeInfo); }
        }
    }

    public static class HeatExchangerProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "HeatExchangerInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityHeatExchangerMaster master;
            if (te instanceof TileEntityHeatExchangerMaster) { master = (TileEntityHeatExchangerMaster)te; }
            else if (te instanceof TileEntityHeatExchangerSlave) {
                master = ((TileEntityHeatExchangerSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            if (master.processTimeRemaining > 0) {
                int currentProg = master.processTimeMax > 0 ? (master.processTimeMax - master.processTimeRemaining) * 100 / master.processTimeMax : 0;
                addProcessPercent(probeInfo, currentProg);
            }
        }
    }

    public static class HighPressureSteamTurbineProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "HighPressureSteamTurbineInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityHighPressureSteamTurbineMaster master;
            if (te instanceof TileEntityHighPressureSteamTurbineMaster) { master = (TileEntityHighPressureSteamTurbineMaster)te; }
            else if (te instanceof TileEntityHighPressureSteamTurbineSlave) {
                master = ((TileEntityHighPressureSteamTurbineSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
        }
    }

    public static class MeltingCrucibleProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "MeltingCrucibleInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityMeltingCrucibleMaster master;
            if (te instanceof TileEntityMeltingCrucibleMaster) { master = (TileEntityMeltingCrucibleMaster)te; }
            else if (te instanceof TileEntityMeltingCrucibleSlave) {
                master = ((TileEntityMeltingCrucibleSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            addTemperatureRaw(probeInfo, master.heatLevel, master.targetTemperature());
            int maxProg = master.processTimeMax;
            int currentProg = maxProg - master.processTimeRemaining;
            int percent = maxProg > 0 ? currentProg * 100 / maxProg : 0;
            addProcessPercent(probeInfo, percent);
            if (master.inventory.get(0).isEmpty()) { addFuelEmpty(probeInfo); }
        }
    }

    public static class RadiatorProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "RadiatorInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntityRadiatorMaster master;
            if (te instanceof TileEntityRadiatorMaster) { master = (TileEntityRadiatorMaster)te; }
            else if (te instanceof TileEntityRadiatorSlave) {
                master = ((TileEntityRadiatorSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            for (RadiatorProcess process : master.processQueue) {
                if (process.getTotalProcessTime() <= 0) { continue; }
                addProcessPercent(probeInfo, process.getTicksProcessed() * 100 / process.getTotalProcessTime());
            }
            probeInfo.text("Reflector efficiency");
            addProcessPercent(probeInfo, (int)Math.round(master.getRadiationEfficiency() * 100.0));
        }
    }

    public static class SolarMelterProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "SolarMelterInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntitySolarMelterMaster master;
            if (te instanceof TileEntitySolarMelterMaster) { master = (TileEntitySolarMelterMaster)te; }
            else if (te instanceof TileEntitySolarMelterSlave) {
                master = ((TileEntitySolarMelterSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            addTemperatureRaw(probeInfo, master.heatLevel, master.targetTemperature());
            int maxProg = master.processTimeMax;
            int currentProg = maxProg - master.processTimeRemaining;
            int percent = maxProg > 0 ? currentProg * 100 / maxProg : 0;
            addProcessPercent(probeInfo, percent);
        }
    }

    public static class SolarTowerProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "SolarTowerInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntitySolarTowerMaster master;
            if (te instanceof TileEntitySolarTowerMaster) { master = (TileEntitySolarTowerMaster)te; }
            else if (te instanceof TileEntitySolarTowerSlave) {
                master = ((TileEntitySolarTowerSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            addTemperatureRaw(probeInfo, master.heatLevel, master.targetTemperature());
            int currentProg = 0;
            if (master.processTimeRemaining > 0 && master.processTimeMax > 0) {
                currentProg = (master.processTimeMax - master.processTimeRemaining) * 100 / master.processTimeMax;
                currentProg = Math.max(0, Math.min(100, currentProg));
            }
            addProcessPercent(probeInfo, currentProg);
            if (master.tanks[0].getFluidAmount() <= 0) { addFuelEmpty(probeInfo); }
        }
    }

    public static class SteamTurbineProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "SteamTurbineInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntitySteamTurbineMaster master;
            if (te instanceof TileEntitySteamTurbineMaster) { master = (TileEntitySteamTurbineMaster)te; }
            else if (te instanceof TileEntitySteamTurbineSlave) {
                master = ((TileEntitySteamTurbineSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            for (FluidTank tank : master.tanks) { addFluidTankDisplay(probeInfo, tank); }
            if (master.tanks[0].getFluidAmount() <= 0) { addFuelEmpty(probeInfo); }
        }
    }

    public static class SteelSheetmetalTankProvider implements IProbeInfoProvider {
        @Override public String getID() { return ImmersiveTechnology.MODID + ":" + "SteelSheetmetalTankInfo"; }

        @Override public void addProbeInfo(ProbeMode mode, IProbeInfo probeInfo, EntityPlayer player, World world, IBlockState blockState, IProbeHitData data) {
            TileEntity te = world.getTileEntity(data.getPos());
            TileEntitySteelSheetmetalTankMaster master;
            if (te instanceof TileEntitySteelSheetmetalTankMaster) { master = (TileEntitySteelSheetmetalTankMaster)te; }
            else if (te instanceof TileEntitySteelSheetmetalTankSlave) {
                master = ((TileEntitySteelSheetmetalTankSlave)te).master();
                if (master == null) { return; }
            }
            else return;
            addFluidTankDisplay(probeInfo, master.tank);
        }
    }

    private static int getFluidColor(@Nullable FluidStack fluid) {
        if (fluid == null) { return 0xff555555; }
        return ImmersiveConvergence.proxy.fluidColor(fluid);
    }
}
