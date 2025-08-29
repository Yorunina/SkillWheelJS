package net.yorunina.skillwheeljs.client.key;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.yorunina.skillwheeljs.SkillWheelJS;

@EventBusSubscriber(
        modid = SkillWheelJS.MODID,
        value = {Dist.CLIENT},
        bus = Bus.MOD
)
public class KeyBindRegistry {
    public KeyBindRegistry() {
    }

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(SkillWheelKeyBind.SKILL_WHEEL);
    }
}
