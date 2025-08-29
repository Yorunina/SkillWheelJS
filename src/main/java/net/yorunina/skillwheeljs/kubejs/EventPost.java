package net.yorunina.skillwheeljs.kubejs;


import net.minecraft.world.item.ItemStack;
import net.yorunina.skillwheeljs.kubejs.event.SkillWheelSelectJS;

import static net.yorunina.skillwheeljs.kubejs.Plugin.SKILL_WHEEL_ITEM_SELECTED;


public class EventPost {
    public static void postSkillWheelItemSelected(ItemStack itemStack) {
            SKILL_WHEEL_ITEM_SELECTED.post(new SkillWheelSelectJS(itemStack));
    }
}
