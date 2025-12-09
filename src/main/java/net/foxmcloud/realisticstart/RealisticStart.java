package net.foxmcloud.realisticstart;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig.Type;

@Mod(RealisticStart.MODID)
public class RealisticStart {
	public static final Logger LOGGER = LogManager.getLogger("RealisticStart");
	public static final String MODNAME = "RealisticStart";
	public static final String MODID = "realisticstart";
	public static final String VERSION = "${mod_version}";
	public static final boolean DEBUG = true;
	private final RealisticStartConfig config = new RealisticStartConfig();

	public RealisticStart() {
		if (DEBUG) logInfo("Initial mod setup started.");
		ModLoadingContext.get().registerConfig(Type.SERVER, this.config.getSpec());
		RealisticStartContent.init();
		MinecraftForge.EVENT_BUS.register(this);
		MinecraftForge.EVENT_BUS.register(new RealisticStartEventHandler());
		if (DEBUG) logInfo("Initial mod setup complete.");
	}

	public static void logInfo(String message) {
		LOGGER.info("[" + RealisticStart.MODNAME + "] " + message);
	}

	public static void logError(String message) {
		LOGGER.error("[" + RealisticStart.MODNAME + "] " + message);
	}
}
