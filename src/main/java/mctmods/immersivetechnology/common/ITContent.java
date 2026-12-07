package mctmods.immersivetechnology.common;

import mctmods.immersivetechnology.ImmersiveTechnology;
import mctmods.immersivetechnology.common.blocks.BlockValve;
import mctmods.immersivetechnology.common.blocks.connectors.BlockConnectors;
import mctmods.immersivetechnology.common.blocks.connectors.tileentities.TileEntityTimer;
import mctmods.immersivetechnology.common.blocks.metal.*;
import mctmods.immersivetechnology.common.blocks.metal.tileentities.*;
import mctmods.immersivetechnology.common.blocks.stone.BlockStoneDecoration;
import mctmods.immersivetechnology.common.blocks.stone.types.BlockType_StoneDecoration;
import mctmods.immersivetechnology.common.blocks.wooden.BlockWoodenCrate;
import mctmods.immersivetechnology.common.blocks.wooden.tileentities.TileEntityCrate;
import mctmods.immersivetechnology.common.fluid.FluidColored;
import mctmods.immersivetechnology.common.items.ItemFormationTool;
import mctmods.immersivetechnology.common.items.ItemITBase;
import mctmods.immersivetechnology.common.multiblocks.metal.BlockMetalMultiblock;
import mctmods.immersivetechnology.common.multiblocks.metal.BlockMetalMultiblock1;
import mctmods.immersivetechnology.common.multiblocks.metal.BlockMetalMultiblock2;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.alternator.TileEntityAlternatorMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.alternator.TileEntityAlternatorSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.alternator.TileEntityITMultiblockPartAlternator;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilerliquid.TileEntityBoilerLiquidMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilerliquid.TileEntityBoilerLiquidSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilerliquid.TileEntityITMultiblockPartBoilerLiquid;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilersolid.TileEntityBoilerSolidMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilersolid.TileEntityBoilerSolidSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilersolid.TileEntityITMultiblockPartBoilerSolid;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilertank.TileEntityBoilerTankMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilertank.TileEntityBoilerTankSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.boilertank.TileEntityITMultiblockPartBoilerTank;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.distiller.TileEntityDistillerMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.distiller.TileEntityDistillerSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.distiller.TileEntityITMultiblockPartDistiller;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.electrolyticcruciblebattery.TileEntityElectrolyticCrucibleBatteryMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.electrolyticcruciblebattery.TileEntityElectrolyticCrucibleBatterySlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.electrolyticcruciblebattery.TileEntityITMultiblockPartElectrolyticCrucibleBattery;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.gasturbine.TileEntityGasTurbineMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.gasturbine.TileEntityGasTurbineSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.gasturbine.TileEntityITMultiblockPartGasTurbine;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.heatexchanger.TileEntityHeatExchangerMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.heatexchanger.TileEntityHeatExchangerSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.heatexchanger.TileEntityITMultiblockPartHeatExchanger;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.highpressuresteamturbine.TileEntityHighPressureSteamTurbineMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.highpressuresteamturbine.TileEntityHighPressureSteamTurbineSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.highpressuresteamturbine.TileEntityITMultiblockPartHighPressureSteamTurbine;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.meltingcrucible.TileEntityITMultiblockPartMeltingCrucible;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.meltingcrucible.TileEntityMeltingCrucibleMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.meltingcrucible.TileEntityMeltingCrucibleSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.radiator.TileEntityITMultiblockPartRadiator;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.radiator.TileEntityITMultiblockPartRadiatorHorizontal;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.radiator.TileEntityRadiatorMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.radiator.TileEntityRadiatorSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarmelter.TileEntityITMultiblockPartSolarMelter;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarmelter.TileEntitySolarMelterMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarmelter.TileEntitySolarMelterSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarreflector.TileEntityITMultiblockPartSolarReflector;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarreflector.TileEntitySolarReflectorMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solarreflector.TileEntitySolarReflectorSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solartower.TileEntityITMultiblockPartSolarTower;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solartower.TileEntitySolarTowerMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.solartower.TileEntitySolarTowerSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steamturbine.TileEntityITMultiblockPartSteamTurbine;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steamturbine.TileEntitySteamTurbineMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steamturbine.TileEntitySteamTurbineSlave;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steelsheetmetaltank.TileEntityITMultiblockPartSteelSheetmetalTank;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steelsheetmetaltank.TileEntitySteelSheetmetalTankMaster;
import mctmods.immersivetechnology.common.multiblocks.metal.tileentities.steelsheetmetaltank.TileEntitySteelSheetmetalTankSlave;
import mctmods.immersivetechnology.common.multiblocks.stone.BlockStoneMultiblock;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.advancedcokeoven.TileEntityAdvancedCokeOvenMaster;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.advancedcokeoven.TileEntityAdvancedCokeOvenSlave;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.advancedcokeoven.TileEntityITMultiblockPartAdvancedCokeOven;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.coolingtower.TileEntityCoolingTowerMaster;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.coolingtower.TileEntityCoolingTowerSlave;
import mctmods.immersivetechnology.common.multiblocks.stone.tileentities.coolingtower.TileEntityITMultiblockPartCoolingTower;
import mctmods.immersivetechnology.common.tileentities.TileEntityITSlab;
import mctmods.immersivetechnology.common.util.ITRecipeLoader;
import mctmods.immersivetechnology.core.config.Config.ITConfig;

import com.immersiveconvergence.api.ICMods;
import com.immersiveconvergence.api.block.ICBlockBase;
import com.immersiveconvergence.api.block.ICSlabFamily;
import com.immersiveconvergence.api.fluid.ICBlockFluid;
import com.immersiveconvergence.api.fluid.ICFluids;
import com.immersiveconvergence.api.multiblock.BlockMatcher;
import com.immersiveconvergence.api.multiblock.MultiblockRegistry;
import com.immersiveconvergence.api.fluid.ICPipes;
import com.immersiveconvergence.common.blocks.pipes.ICPipeRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;

@EventBusSubscriber(modid = ImmersiveTechnology.MODID) public class ITContent {
    /*BLOCKS*/
    public static ArrayList<Block> registeredITBlocks = new ArrayList<>();

    /*MULTIBLOCKS*/
    public static ICBlockBase<?> blockMetalMultiblock;
    public static ICBlockBase<?> blockMetalMultiblock1;
    public static ICBlockBase<?> blockMetalMultiblock2;
    public static ICBlockBase<?> blockStoneMultiblock;

    /*CONNECTORS*/
    public static ICBlockBase<?> blockConnectors;

    /*METAL*/
    public static ICBlockBase<?> blockMetalDevice;
    public static ICBlockBase<?> blockMetalTrash;
    public static ICBlockBase<?> blockValve;
    public static ICBlockBase<?> blockMetalDecoration;

    /*STONE*/
    public static ICBlockBase<?> blockStoneDecoration;
    public static ICSlabFamily<BlockType_StoneDecoration> blockStoneDecorationSlabs;

    /*WOODEN*/
    public static ICBlockBase<?> blockWoodenCrate;

    /*FLUID BLOCKS*/
    public static ICBlockFluid blockFluidDistWater;
    public static ICBlockFluid blockFluidSteam;
    public static ICBlockFluid blockFluidExhaustSteam;
    public static ICBlockFluid blockFlueGas;
    public static ICBlockFluid blockFluidHighPressureSteam;
    public static ICBlockFluid blockFluidHotWater;
    public static ICBlockFluid blockFluidMoltenSalt;
    public static ICBlockFluid blockFluidMoltenSodium;
    public static ICBlockFluid blockFluidSuperheatedMoltenSodium;
    public static ICBlockFluid blockFluidChlorine;

    /*ITEMS*/
    public static ArrayList<Item> registeredITItems = new ArrayList<>();

    /*MATERIALS*/
    public static Item itemMaterial;
    public static Item itemFormationTool;

    /*FLUIDS*/
    public static Fluid fluidDistWater;
    public static Fluid fluidSteam;
    public static Fluid fluidExhaustSteam;
    public static Fluid fluidFlueGas;
    public static Fluid fluidHighPressureSteam;
    public static Fluid fluidHotWater;
    public static Fluid fluidMoltenSalt;
    public static Fluid fluidMoltenSodium;
    public static Fluid fluidSuperheatedMoltenSodium;
    public static Fluid fluidChlorine;
    public static TileEntityITMultiblockPartAdvancedCokeOven multiblockAdvancedCokeOven;
    public static TileEntityITMultiblockPartBoilerTank multiblockBoilerTank;
    public static TileEntityITMultiblockPartBoilerLiquid multiblockBoilerLiquid;
    public static TileEntityITMultiblockPartBoilerSolid multiblockBoilerSolid;
    public static TileEntityITMultiblockPartDistiller multiblockDistiller;
    public static TileEntityITMultiblockPartSolarTower multiblockSolarTower;
    public static TileEntityITMultiblockPartSolarReflector multiblockSolarReflector;
    public static TileEntityITMultiblockPartAlternator multiblockAlternator;
    public static TileEntityITMultiblockPartSteamTurbine multiblockSteamTurbine;
    public static TileEntityITMultiblockPartCoolingTower multiblockCoolingTower;
    public static TileEntityITMultiblockPartGasTurbine multiblockGasTurbine;
    public static TileEntityITMultiblockPartHeatExchanger multiblockHeatExchanger;
    public static TileEntityITMultiblockPartHighPressureSteamTurbine multiblockHighPressureSteamTurbine;
    public static TileEntityITMultiblockPartElectrolyticCrucibleBattery multiblockElectrolyticCrucibleBattery;
    public static TileEntityITMultiblockPartMeltingCrucible multiblockMeltingCrucible;
    public static TileEntityITMultiblockPartRadiator multiblockRadiator;
    public static TileEntityITMultiblockPartSolarMelter multiblockSolarMelter;
    public static TileEntityITMultiblockPartSteelSheetmetalTank multiblockSteelSheetmetalTank;

    public static void preInit() {

        /*MULTIBLOCKS*/
        blockMetalMultiblock = new BlockMetalMultiblock();
        blockMetalMultiblock1 = new BlockMetalMultiblock1();
        blockMetalMultiblock2 = new BlockMetalMultiblock2();
        blockStoneMultiblock = new BlockStoneMultiblock();

        /*CONNECTORS*/
        if (ICMods.immersiveEngineering()) { blockConnectors = new BlockConnectors(); }

        /*METAL*/
        blockMetalTrash = new BlockMetalTrash();
        if (ICMods.ieContent()) { blockValve = new BlockValve(); }
        if (ITConfig.Multiblocks.enable.enable_advancedCokeOven) { blockMetalDevice = new BlockMetalDevice(); }

        blockMetalDecoration = new BlockMetalDecoration();

        /*STONE*/
        blockStoneDecoration = new BlockStoneDecoration();
        blockStoneDecorationSlabs = new ICSlabFamily<>(blockStoneDecoration, BlockType_StoneDecoration.class, "stone_decoration_slab");
        for (ICBlockBase<?> slab : new ICBlockBase<?>[] {blockStoneDecorationSlabs.bottom, blockStoneDecorationSlabs.top, blockStoneDecorationSlabs.doubleSlab}) { slab.setMetaExplosionResistance(BlockType_StoneDecoration.COKEBRICK_REINFORCED.getMeta(), 180).setHardness(2.0F).setResistance(10.0F); }

        /*WOODEN*/
        blockWoodenCrate = new BlockWoodenCrate();

        /*FLUIDS*/
        fluidSteam = ICFluids.register(new FluidColored("steam", 0x3E444F, 1000, -100, 500, true));
        fluidExhaustSteam = ICFluids.register(new FluidColored("exhauststeam", 0xC1C1C5, 500, -100, 500, true));
        fluidDistWater = ICFluids.register(new FluidColored("distwater", 0x7079E0, 1000, 1000, false));
        fluidFlueGas = ICFluids.register(new FluidColored("fluegas", 0xFFFFFF, -100, 500, true));
        fluidHighPressureSteam = ICFluids.register(new FluidColored("highpressuresteam", 0x606978, 1500, -300, 500, true));
        fluidHotWater = ICFluids.register(new FluidColored("hotwater", 0x0dffff, 350, 1000, 1000, false));
        fluidMoltenSalt = ICFluids.register(new FluidColored("moltensalt", 0xc4c6c7, 1100, 2170, 10000));
        fluidMoltenSodium = ICFluids.register(new FluidColored("moltensodium", 0xc2c2c2, 400, 927, 10000));
        fluidSuperheatedMoltenSodium = ICFluids.register(new FluidColored("superheatedmoltensodium", 0xaea0a2, 927, 1000, 10000));
        fluidChlorine = ICFluids.register(new FluidColored("chlorine", 0xc0e67b, 300, -100, 1000, true));

        /*FLUID BLOCKS*/
        blockFluidSteam = fluidBlock("fluidSteam", fluidSteam, Material.WATER);
        blockFluidExhaustSteam = fluidBlock("exhaustSteam", fluidExhaustSteam, Material.WATER);
        blockFluidDistWater = fluidBlock("fluidDistWater", fluidDistWater, Material.WATER);
        blockFlueGas = fluidBlock("fluidFlueGas", fluidFlueGas, Material.WATER);
        blockFluidHighPressureSteam = fluidBlock("fluidHighPressureSteam", fluidHighPressureSteam, Material.WATER);
        blockFluidHotWater = fluidBlock("fluidHotWater", fluidHotWater, Material.WATER);
        blockFluidMoltenSalt = fluidBlock("fluidMoltenSalt", fluidMoltenSalt, Material.LAVA);
        blockFluidMoltenSodium = fluidBlock("fluidMoltenSodium", fluidMoltenSodium, Material.LAVA);
        blockFluidSuperheatedMoltenSodium = fluidBlock("fluidSuperheatedMoltenSodium", fluidSuperheatedMoltenSodium, Material.LAVA);
        blockFluidChlorine = fluidBlock("fluidChlorine", fluidChlorine, Material.WATER);

        /*ITEMS*/
        itemMaterial = new ItemITBase("material", 64, "salt");
        itemFormationTool = new ItemFormationTool();
    }

    public static void init() {
        BlockMatcher.addGenericOreNames("blockSteel", "blockSheetmetalSteel", "blockSheetmetalIron", "blockSheetmetalSilver", "slabSheetmetalSteel", "scaffoldingSteel", "fenceSteel", "blockNickel", "blockTungsten", "blockSheetmetalNickel", "blockSheetmetalTungsten", "blockFurnace");

        /*TILE ENTITIES*/
        registerTile(TileEntityITSlab.class);
        registerTile(TileEntityTrashItem.class);
        registerTile(TileEntityTrashFluid.class);
        registerTile(TileEntityTrashEnergy.class);
        registerTile(TileEntityCrate.class);
        if (ICMods.immersiveEngineering()) { registerTile(TileEntityTimer.class); }
        if (ICMods.ieContent()) {
            registerTile(TileEntityFluidValve.class);
            registerTile(TileEntityLoadController.class);
            registerTile(TileEntityStackLimiter.class);
        }
        registerTile(TileEntityRotorCreative.class);
        registerTile(TileEntityHeatCreative.class);

        if (ITConfig.Multiblocks.enable.enable_advancedCokeOven) {
            registerTile(TileEntityAdvancedCokeOvenSlave.class);
            registerTile(TileEntityAdvancedCokeOvenMaster.class);
            registerTile(TileEntityAdvancedCokeOvenBaseheater.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartAdvancedCokeOven.instance);
            multiblockAdvancedCokeOven = TileEntityITMultiblockPartAdvancedCokeOven.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_boiler) {
            registerTileAlias(TileEntityBoilerTankSlave.class, "BoilerSlave");
            registerTileAlias(TileEntityBoilerTankMaster.class, "BoilerMaster");
            MultiblockRegistry.register(TileEntityITMultiblockPartBoilerTank.instance);
            multiblockBoilerTank = TileEntityITMultiblockPartBoilerTank.instance;
            registerTile(TileEntityBoilerLiquidSlave.class);
            registerTile(TileEntityBoilerLiquidMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartBoilerLiquid.instance);
            multiblockBoilerLiquid = TileEntityITMultiblockPartBoilerLiquid.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_boilerSolid) {
            registerTile(TileEntityBoilerSolidSlave.class);
            registerTile(TileEntityBoilerSolidMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartBoilerSolid.instance);
            multiblockBoilerSolid = TileEntityITMultiblockPartBoilerSolid.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_distiller) {
            registerTile(TileEntityDistillerSlave.class);
            registerTile(TileEntityDistillerMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartDistiller.instance);
            multiblockDistiller = TileEntityITMultiblockPartDistiller.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_solarTower) {
            registerTile(TileEntitySolarTowerSlave.class);
            registerTile(TileEntitySolarTowerMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartSolarTower.instance);
            multiblockSolarTower = TileEntityITMultiblockPartSolarTower.instance;
            registerTile(TileEntitySolarReflectorSlave.class);
            registerTile(TileEntitySolarReflectorMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartSolarReflector.instance);
            multiblockSolarReflector = TileEntityITMultiblockPartSolarReflector.instance;
        }
        boolean alternatorRegistered = false;
        if (ITConfig.Multiblocks.enable.enable_steamTurbine) {
            registerTile(TileEntityAlternatorSlave.class);
            registerTile(TileEntityAlternatorMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartAlternator.instance);
            multiblockAlternator = TileEntityITMultiblockPartAlternator.instance;
            alternatorRegistered = true;
            registerTile(TileEntitySteamTurbineSlave.class);
            registerTile(TileEntitySteamTurbineMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartSteamTurbine.instance);
            multiblockSteamTurbine = TileEntityITMultiblockPartSteamTurbine.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_coolingTower) {
            registerTile(TileEntityCoolingTowerSlave.class);
            registerTile(TileEntityCoolingTowerMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartCoolingTower.instance);
            multiblockCoolingTower = TileEntityITMultiblockPartCoolingTower.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_gasTurbine) {
            if (!alternatorRegistered) {
                registerTile(TileEntityAlternatorSlave.class);
                registerTile(TileEntityAlternatorMaster.class);
                MultiblockRegistry.register(TileEntityITMultiblockPartAlternator.instance);
                multiblockAlternator = TileEntityITMultiblockPartAlternator.instance;
                alternatorRegistered = true;
            }
            registerTile(TileEntityGasTurbineSlave.class);
            registerTile(TileEntityGasTurbineMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartGasTurbine.instance);
            multiblockGasTurbine = TileEntityITMultiblockPartGasTurbine.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_heatExchanger) {
            registerTile(TileEntityHeatExchangerSlave.class);
            registerTile(TileEntityHeatExchangerMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartHeatExchanger.instance);
            multiblockHeatExchanger = TileEntityITMultiblockPartHeatExchanger.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_highPressureSteamTurbine) {
            if (!alternatorRegistered) {
                registerTile(TileEntityAlternatorSlave.class);
                registerTile(TileEntityAlternatorMaster.class);
                MultiblockRegistry.register(TileEntityITMultiblockPartAlternator.instance);
                multiblockAlternator = TileEntityITMultiblockPartAlternator.instance;
            }
            registerTile(TileEntityHighPressureSteamTurbineSlave.class);
            registerTile(TileEntityHighPressureSteamTurbineMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartHighPressureSteamTurbine.instance);
            multiblockHighPressureSteamTurbine = TileEntityITMultiblockPartHighPressureSteamTurbine.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_electrolyticCrucibleBattery) {
            registerTile(TileEntityElectrolyticCrucibleBatterySlave.class);
            registerTile(TileEntityElectrolyticCrucibleBatteryMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartElectrolyticCrucibleBattery.instance);
            multiblockElectrolyticCrucibleBattery = TileEntityITMultiblockPartElectrolyticCrucibleBattery.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_meltingCrucible) {
            registerTile(TileEntityMeltingCrucibleSlave.class);
            registerTile(TileEntityMeltingCrucibleMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartMeltingCrucible.instance);
            multiblockMeltingCrucible = TileEntityITMultiblockPartMeltingCrucible.instance;
        }
        if (ITConfig.Multiblocks.enable.enable_radiator) {
            registerTile(TileEntityRadiatorSlave.class);
            registerTile(TileEntityRadiatorMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartRadiator.instance);
            multiblockRadiator = TileEntityITMultiblockPartRadiator.instance;
            MultiblockRegistry.register(TileEntityITMultiblockPartRadiatorHorizontal.instance);
        }
        if (ITConfig.Multiblocks.enable.enable_solarMelter) {
            registerTile(TileEntitySolarMelterSlave.class);
            registerTile(TileEntitySolarMelterMaster.class);
            MultiblockRegistry.register(TileEntityITMultiblockPartSolarMelter.instance);
            multiblockSolarMelter = TileEntityITMultiblockPartSolarMelter.instance;
        }

        registerTile(TileEntitySteelSheetmetalTankSlave.class);
        registerTile(TileEntitySteelSheetmetalTankMaster.class);
        MultiblockRegistry.register(TileEntityITMultiblockPartSteelSheetmetalTank.instance);
        multiblockSteelSheetmetalTank = TileEntityITMultiblockPartSteelSheetmetalTank.instance;
        if (ICPipeRegistry.replacing()) {
            ICPipes.addNormallyPressurized(FluidRegistry.getFluid("water"));
            ICPipes.addNormallyPressurized(FluidRegistry.getFluid("steam"));
            ICPipes.addNormallyPressurized(FluidRegistry.getFluid("fluegas"));
            ICPipes.addNormallyPressurized(FluidRegistry.getFluid("exhauststeam"));
            ICPipes.addNormallyPressurized(FluidRegistry.getFluid("highpressuresteam"));
        }
    }

    @SubscribeEvent public static void registerRecipes(RegistryEvent.Register<IRecipe> event) { ITRecipeLoader.loadRecipes(); }

    @SuppressWarnings("deprecation") public static void registerTile(Class<? extends TileEntity> tile) {
        String tileEntity = tile.getSimpleName();
        tileEntity = tileEntity.substring(tileEntity.indexOf("TileEntity") + "TileEntity".length());
        GameRegistry.registerTileEntity(tile, ImmersiveTechnology.MODID + ":" + tileEntity);
    }

    @SuppressWarnings("deprecation") public static void registerTileAlias(Class<? extends TileEntity> tile, String alias) { GameRegistry.registerTileEntity(tile, ImmersiveTechnology.MODID + ":" + alias); }

    @SubscribeEvent public static void registerBlocks(RegistryEvent.Register<Block> event) {
        for (Block block : registeredITBlocks) { event.getRegistry().register(block.setRegistryName(createRegistryName(block.getTranslationKey()))); }
    }

    @SubscribeEvent public static void registerItems(RegistryEvent.Register<Item> event) {
        for (Item item : registeredITItems) { event.getRegistry().register(item.setRegistryName(createRegistryName(item.getTranslationKey()))); }
        registerOres();
    }

    private static ICBlockFluid fluidBlock(String name, Fluid fluid, Material material) {
        ICBlockFluid block = new ICBlockFluid(fluid, material, ImmersiveTechnology.MODID, name);
        registeredITBlocks.add(block);
        return block;
    }

    private static ResourceLocation createRegistryName(String unlocalized) {
        unlocalized = unlocalized.substring(unlocalized.indexOf("immersive"));
        unlocalized = unlocalized.replaceFirst("\\.", ":");
        return new ResourceLocation(unlocalized);
    }

    public static void registerOres() {
        OreDictionary.registerOre("dustSalt", itemMaterial);
        OreDictionary.registerOre("itemSalt", itemMaterial);
        OreDictionary.registerOre("foodSalt", itemMaterial);
        OreDictionary.registerOre("blockFurnace", new ItemStack(Blocks.FURNACE, 1, OreDictionary.WILDCARD_VALUE));
    }

    public static Object manualConfig(String key) {
        switch (key) {
            case "cokeOvenBaseheater_consumption": return ITConfig.Multiblocks.advancedCokeOvenBaseheater.advancedCokeOvenBaseheater_energy_consumption;
            case "alternator_energyPerTickPerPort": return ITConfig.Multiblocks.alternator.alternator_energy_perTick / 6;
            case "alternator_energyStorage": return ITConfig.Multiblocks.alternator.alternator_energy_capacitorSize;
            case "alternator_energyPerTick": return ITConfig.Multiblocks.alternator.alternator_energy_perTick;
            case "boilerTank_tankSize": return ITConfig.Multiblocks.boilerTank.boilerTank_tankSize;
            case "solarTower_minRange": return ITConfig.Multiblocks.solarReflector.solarReflector_minRange;
            case "solarTower_maxRange": return ITConfig.Multiblocks.solarReflector.solarReflector_maxRange;
            case "steamTurbine_timeToMax": return secondsToFullSpeed(ITConfig.Multiblocks.steamTurbine.steamTurbine_baseMass, ITConfig.Multiblocks.steamTurbine.steamTurbine_driveTorque, ITConfig.Multiblocks.steamTurbine.steamTurbine_friction, TileEntitySteamTurbineMaster.maxSpeed());
            case "highPressureSteamTurbine_timeToMax": return secondsToFullSpeed(ITConfig.Multiblocks.highPressureSteamTurbine.highPressureSteamTurbine_baseMass, ITConfig.Multiblocks.highPressureSteamTurbine.highPressureSteamTurbine_driveTorque, ITConfig.Multiblocks.highPressureSteamTurbine.highPressureSteamTurbine_friction, TileEntityHighPressureSteamTurbineMaster.maxSpeed());
            case "steelTank_tankSize": return ITConfig.Multiblocks.steelTank.steelTank_tankSize;
            default: return null;
        }
    }

    private static int secondsToFullSpeed(double mass, double torque, double friction, int maxSpeed) {
        double drag = Math.max(0, torque - friction) / maxSpeed;
        if (drag <= 0) { return 0; }
        return (int)Math.round(Math.log(100) * (mass / drag) / 20);
    }

}
