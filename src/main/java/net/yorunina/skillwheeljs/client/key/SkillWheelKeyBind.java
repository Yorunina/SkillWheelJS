package net.yorunina.skillwheeljs.client.key;

import com.mojang.blaze3d.platform.InputConstants.Type;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;
import net.yorunina.skillwheeljs.SkillWheelJS;

public class SkillWheelKeyBind {
    private static final String SKILL_WHEEL_KEY_CATEGORY = "skill_wheel_key_category";
    public static KeyMapping SKILL_WHEEL;


    public static KeyMapping register(ResourceLocation id, String category, int defaultKey) {
        String namespace = id.getNamespace();
        return new KeyMapping("key." + namespace + "." + id.getPath(),
                Type.KEYSYM, defaultKey,
                "category." + namespace + "." + category);
    }

    static {
        SKILL_WHEEL = register(ResourceLocation.fromNamespaceAndPath(SkillWheelJS.MODID, "skill_wheel"), SKILL_WHEEL_KEY_CATEGORY, 85);
    }
}
