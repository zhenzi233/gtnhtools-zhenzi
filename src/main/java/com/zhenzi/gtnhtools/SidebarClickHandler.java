package com.zhenzi.gtnhtools;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import serverutils.events.client.CustomClickEvent;

/**
 * Receives the ServerUtilities custom click events produced by our sidebar buttons.
 */
public class SidebarClickHandler {

    @SubscribeEvent
    public void onCustomClick(CustomClickEvent event) {
        IToolAction action = SidebarActions.get(event.getID());
        if (action == null) {
            return;
        }

        event.setCanceled(true);
        try {
            action.run();
        } catch (Throwable t) {
            GtnhTools.LOG.error("Sidebar action {} failed", event.getID(), t);
        }
    }
}
