package com.zhenzi.gtnhtools.action;

import net.minecraft.client.Minecraft;

import com.zhenzi.gtnhtools.IToolAction;

import betterquesting.api.storage.BQ_Settings;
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

        // Same logic as the quest book item: honour BQ's "use bookmark" setting, so picking the
        // button lands on the quest screen that was open last instead of the home splash.
        if (BQ_Settings.useBookmark && GuiHome.bookmark != null) {
            mc.displayGuiScreen(GuiHome.bookmark);
        } else {
            mc.displayGuiScreen(new GuiHome(mc.currentScreen));
        }
    }
}
