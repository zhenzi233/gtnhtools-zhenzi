package com.zhenzi.gtnhtools.action;

import net.minecraft.client.Minecraft;

import com.zhenzi.gtnhtools.IToolAction;

import betterquesting.client.gui2.GuiHome;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

/**
 * Opens the BetterQuesting quest book, exactly like right-clicking the quest book item.
 */
@SideOnly(Side.CLIENT)
public class OpenQuestBookAction implements IToolAction {

    @Override
    public void run() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) {
            return;
        }
        mc.displayGuiScreen(new GuiHome(mc.currentScreen));
    }
}
