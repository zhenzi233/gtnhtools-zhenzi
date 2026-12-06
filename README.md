# gtnhtools-zhenzi

Tiny **client-side** addon that adds extra buttons to the **ServerUtilities** sidebar in GTNH 2.9.x.

## Buttons

| Button | What it does |
|---|---|
| Quest Book (任务书) | Opens the BetterQuesting quest book — same as right-clicking the quest book item |

## How it works

ServerUtilities scans every mod's `assets/<modid>/sidebar_buttons.json` on resource reload and
turns each entry into a sidebar button. A button's `click` value is dispatched as a
`CustomClickEvent` (`custom:<domain>:<path>`), which this mod listens to.

`src/main/resources/assets/gtnhtools/sidebar_buttons.json`:

```json
{
  "quest_book": {
    "group": "serverutilities:info",
    "icon": "questbook:textures/items/ItemQuestBook.png",
    "x": 160,
    "click": "custom:gtnhtools:open_quest_book"
  }
}
```

Adding another button later is two steps:

1. add an entry to `sidebar_buttons.json`;
2. `SidebarActions.register("gtnhtools:<id>", new YourAction());`.

The button can be toggled off like any built-in one via
`.minecraft/serverutilities/client/sidebar_buttons.json` (`"gtnhtools": {"quest_book": false}`)
or the sidebar config GUI.

## Building

Java 17 JDK, then `./gradlew build`; the jar lands in `build/libs/`.

## License

LGPL-3.0, see LICENSE.
