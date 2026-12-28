package net.yorunina.skillwheeljs.client.ui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.yorunina.skillwheeljs.SkillWheelJS;
import net.yorunina.skillwheeljs.kubejs.EventPost;

import java.util.ArrayList;
import java.util.List;

public class SkillWheelOverlay implements IGuiOverlay {
    public static SkillWheelOverlay INSTANCE = new SkillWheelOverlay();
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(SkillWheelJS.MODID, "textures/gui/icons.png");

    private final WheelMotion motion = new WheelMotion();
    private int hovered = -1;
    public boolean active;
    public List<ItemStack> skillItems = new ArrayList<>();

    public void open() {
        if (skillItems.isEmpty()) return;
        motion.open(System.nanoTime());
        active = true;
        Minecraft.getInstance().mouseHandler.releaseMouse();
    }

    public void close() {
        motion.close(System.nanoTime());
        active = false;
        hovered = -1;
        Minecraft.getInstance().mouseHandler.grabMouse();
    }

    public List<ItemStack> getSkillItems() {
        return skillItems;
    }

    public void setSkillItems(List<ItemStack> itemList) {
        skillItems = itemList;
    }

    private float scale(int count) {
        var window = Minecraft.getInstance().getWindow();
        int side = Math.min(window.getGuiScaledWidth(), window.getGuiScaledHeight());
        return Math.min(1f, side / (2f * (WheelLayout.radius(count) + 20)));
    }

    private double cursor(Minecraft mc, int count) {
        var window = mc.getWindow();
        double dx = mc.mouseHandler.xpos() * window.getGuiScaledWidth() / window.getScreenWidth() - window.getGuiScaledWidth() / 2;
        double dy = mc.mouseHandler.ypos() * window.getGuiScaledHeight() / window.getScreenHeight() - window.getGuiScaledHeight() / 2;
        float scale = scale(count);
        return WheelLayout.cursor(count, dx / scale, dy / scale);
    }

    public void confirm() {
        var mc = Minecraft.getInstance();
        int count = skillItems.size();
        int index = WheelLayout.index(count, cursor(mc, count));
        close();
        if (index >= 0 && mc.player != null && mc.screen == null) {
            EventPost.postSkillWheelItemSelected(skillItems.get(index));
        }
    }

    @Override
    public void render(ForgeGui gui, GuiGraphics graphics, float partialTick, int screenWidth, int screenHeight) {
        if (!motion.visible()) return;
        var mc = Minecraft.getInstance();
        int count = skillItems.size();
        if (mc.player == null || mc.screen != null || count == 0 || (active && mc.mouseHandler.isMouseGrabbed())) {
            if (active) close();
            motion.reset();
            return;
        }
        double cursor = active ? cursor(mc, count) : -1;
        int selected = WheelLayout.index(count, cursor);
        if (!motion.update(System.nanoTime(), count, cursor)) return;
        if (selected != hovered) {
            hovered = selected;
            if (selected >= 0) {
                mc.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
            }
        }
        float scale = scale(count);
        double pixels = mc.getWindow().getGuiScale() * scale;
        PoseStack pose = graphics.pose();
        pose.pushPose();
        pose.translate(screenWidth / 2, screenHeight / 2, 0);
        pose.scale(scale, scale, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        try {
            for (int i = 0; i < count; i++) {
                var slot = motion.slot(i);
                ItemStack item = skillItems.get(i);
                pose.pushPose();
                try {
                    pose.translate(Math.round(slot.x * pixels) / pixels, Math.round(slot.y * pixels) / pixels, 0);
                    pose.scale(slot.scale, slot.scale, 1);
                    RenderSystem.enableBlend();
                    graphics.blit(TEXTURE, -16, -16, selected == i ? 32 : 0, 0, 32, 32);
                    if (item == null || item.isEmpty()) continue;
                    graphics.renderItem(item, -8, -8);
                    float cooldown = mc.player.getCooldowns().getCooldownPercent(item.getItem(), partialTick);
                    if (cooldown > 0) {
                        int height = Math.min(16, (int) Math.ceil(16 * cooldown));
                        RenderSystem.enableBlend();
                        graphics.blit(TEXTURE, -8, 8 - height, 200, 0, 32, 16, height, 256, 256);
                    }
                } finally {
                    pose.popPose();
                }
            }
        } finally {
            pose.popPose();
            RenderSystem.disableBlend();
        }
    }
}
