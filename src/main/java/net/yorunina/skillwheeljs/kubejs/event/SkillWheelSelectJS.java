package net.yorunina.skillwheeljs.kubejs.event;

import dev.latvian.mods.kubejs.client.ClientEventJS;
import net.minecraft.world.item.ItemStack;

public class SkillWheelSelectJS extends ClientEventJS {

    private final ItemStack organItem;
    public SkillWheelSelectJS(ItemStack itemStack) {
        super();
        this.organItem = itemStack;
    }

    public ItemStack getOrganItem() {
        return this.organItem;
    }
}
