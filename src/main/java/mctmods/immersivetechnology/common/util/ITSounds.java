package mctmods.immersivetechnology.common.util;

import com.immersiveconvergence.api.client.ICSoundEvent;
import mctmods.immersivetechnology.ImmersiveTechnology;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused") public class ITSounds {
	static List<ICSoundEvent> registeredEvents = new ArrayList<>();
	public static ICSoundEvent advancedCokeOven = registerSound("advancedCokeOven");
	public static ICSoundEvent advancedCokeOvenFan = registerSound("advancedCokeOvenFan");
	public static ICSoundEvent alternator = registerSound("alternator");
	public static ICSoundEvent boilerLiquid = registerSound("boilerLiquid");
	public static ICSoundEvent boilerSolid = registerSound("boilerSolid");
	public static ICSoundEvent pilot = registerSound("pilot");
	public static ICSoundEvent coolingTower = registerSound("coolingTower");
	public static ICSoundEvent distiller = registerSound("distiller");
	public static ICSoundEvent electrolyticCrucibleBattery = registerSound("electrolyticCrucibleBattery");
	public static ICSoundEvent gasIgnite = registerSound("gasIgnite");
	public static ICSoundEvent gasTurbineArc = registerSound("gasTurbineArc");
	public static ICSoundEvent gasTurbineRunning = registerSound("gasTurbineRunning");
	public static ICSoundEvent gasTurbineSpark = registerSound("gasTurbineSpark");
	public static ICSoundEvent gasTurbineStarter = registerSound("gasTurbineStarter");
	public static ICSoundEvent heatExchanger = registerSound("heatExchanger");
	public static ICSoundEvent meltingCrucible = registerSound("meltingCrucible");
	public static ICSoundEvent pressureRelease = registerSound("pressureRelease");
	public static ICSoundEvent solarMelter = registerSound("solarMelter");
	public static ICSoundEvent solarTower = registerSound("solarTower");
	public static ICSoundEvent steamTurbine = registerSound("steamTurbine");

	private static ICSoundEvent registerSound(String name) {
		return ICSoundEvent.create(ImmersiveTechnology.MODID, name, registeredEvents);
	}

	public static void init() {
		ICSoundEvent.registerAll(registeredEvents);
	}
}
