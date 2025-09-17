package com.unease.projectilekb;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.fabricmc.api.ModInitializer;

public class ProjectileKB implements ModInitializer {

	public static final Logger logger = LogManager.getLogger("ProjectileKB");
	
	@Override
	public void onInitialize() {
		logger.info("Initializing...");
	}
}
