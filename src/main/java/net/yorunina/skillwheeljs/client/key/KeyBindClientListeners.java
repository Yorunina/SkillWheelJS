package net.yorunina.skillwheeljs.client.key;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.yorunina.skillwheeljs.SkillWheelJS;
import net.yorunina.skillwheeljs.client.ui.SkillWheelOverlay;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;

@Mod.EventBusSubscriber(modid = SkillWheelJS.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class KeyBindClientListeners {
    public KeyBindClientListeners() {
    }

    private static final ArrayList<KeyState> KEY_STATES = new ArrayList<>();
    private static final KeyState SKILL_WHEEL_STATE = registerKeyState(SkillWheelKeyBind.SKILL_WHEEL);

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        handleInputEvent(event.getKey(), event.getAction());
    }

    @SubscribeEvent
    public static void onMouseInput(InputEvent.MouseButton.Pre event) {
        if (event.getButton() == GLFW.GLFW_MOUSE_BUTTON_LEFT && event.getAction() == InputConstants.PRESS && SkillWheelOverlay.INSTANCE.active
                && Minecraft.getInstance().screen == null) {
            SkillWheelOverlay.INSTANCE.confirm();
            event.setCanceled(true);
            return;
        }
        handleInputEvent(event.getButton(), event.getAction());
    }

    private static void handleInputEvent(int button, int action) {
        var minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null) {
            return;
        }



        if (SKILL_WHEEL_STATE.wasPressed()) {
            if (minecraft.screen == null) {
                SkillWheelOverlay.INSTANCE.open();
            }
        }
        if (SKILL_WHEEL_STATE.wasReleased()) {
            if (minecraft.screen == null && SkillWheelOverlay.INSTANCE.active) {
                SkillWheelOverlay.INSTANCE.close();
            }
        }

        update();
    }


    private static void update() {
        for (KeyState k : KEY_STATES) {
            k.update();
        }
    }

    private static KeyState registerKeyState(KeyMapping key) {
        var k = new KeyState(key);
        KEY_STATES.add(k);
        return k;
    }
}
