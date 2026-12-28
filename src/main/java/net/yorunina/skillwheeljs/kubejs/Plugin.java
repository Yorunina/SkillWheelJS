package net.yorunina.skillwheeljs.kubejs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;
import dev.latvian.mods.kubejs.script.BindingsEvent;
import net.yorunina.skillwheeljs.client.ui.SkillWheelOverlay;
import net.yorunina.skillwheeljs.kubejs.event.SkillWheelSelectJS;

public class Plugin extends KubeJSPlugin {

    public static EventGroup EVENT_GROUP = EventGroup.of("SkillWheelEvents");

    public static EventHandler SKILL_WHEEL_ITEM_SELECTED = EVENT_GROUP
            .client("itemSelected", () -> SkillWheelSelectJS.class);

    @Override
    public void registerEvents() {
        EVENT_GROUP.register();
    }

    @Override
    public void registerBindings(BindingsEvent event) {
        if (event.getType().isClient()) {
            event.add("SkillWheelOverlay", SkillWheelOverlay.INSTANCE);
        }
    }
}
