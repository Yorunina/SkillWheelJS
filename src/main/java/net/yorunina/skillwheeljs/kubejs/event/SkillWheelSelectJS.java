package net.yorunina.skillwheeljs.kubejs.event;

import dev.latvian.mods.kubejs.client.ClientEventJS;
import net.minecraft.world.item.ItemStack;

public class SkillWheelSelectJS extends ClientEventJS {

    private final ItemStack activeItem;
    public SkillWheelSelectJS(ItemStack itemStack) {
        super();
        this.activeItem = itemStack;
    }

    public ItemStack getActiveItem() {
        return this.activeItem;
    }
}
