package com.zhenzi.gtnhtools;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

/**
 * Client-only addon that feeds extra buttons into the ServerUtilities sidebar.
 * Buttons are declared in assets/gtnhtools/sidebar_buttons.json and handled by {@link SidebarActions}.
 */
@Mod(
    modid = GtnhTools.MODID,
    name = GtnhTools.MOD_NAME,
    version = Tags.VERSION,
    acceptedMinecraftVersions = "[1.7.10]",
    dependencies = "after:serverutilities;after:betterquesting")
public class GtnhTools {

    public static final String MODID = "gtnhtools";
    public static final String MOD_NAME = "gtnhtools-zhenzi";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @SidedProxy(clientSide = "com.zhenzi.gtnhtools.ClientProxy", serverSide = "com.zhenzi.gtnhtools.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }
}
