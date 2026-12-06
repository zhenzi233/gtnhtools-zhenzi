package com.zhenzi.gtnhtools;

import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.util.ResourceLocation;

import com.zhenzi.gtnhtools.action.OpenQuestBookAction;

/**
 * Registry of clickable sidebar actions, keyed by the id used in the button JSON
 * ({@code "click": "custom:gtnhtools:open_quest_book"}).
 * <p>
 * Adding a button later is two steps: drop its entry into
 * {@code assets/gtnhtools/sidebar_buttons.json} and register a matching action here.
 */
public final class SidebarActions {

    private static final Map<ResourceLocation, IToolAction> ACTIONS = new LinkedHashMap<>();

    private SidebarActions() {}

    public static void register(String id, IToolAction action) {
        ACTIONS.put(new ResourceLocation(id), action);
    }

    public static IToolAction get(ResourceLocation id) {
        return ACTIONS.get(id);
    }

    public static void registerBuiltin() {
        register("gtnhtools:open_quest_book", new OpenQuestBookAction());
    }
}
