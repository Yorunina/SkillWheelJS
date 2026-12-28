package net.yorunina.skillwheeljs.client.ui;

final class WheelMotion {
    private static final double RESPONSE = 36;
    private static final double OPEN_SECONDS = 0.155;
    private static final double CLOSE_SECONDS = 0.105;
    private Slot[] slots = new Slot[0];
    private long lastFrame;
    private boolean showing;
    private double progress;

    static final class Slot {
        private double focus, velocity;
        float x, y, scale;

        private void approach(double target, double dt, double decay) {
            double offset = focus - target;
            double change = (velocity + RESPONSE * offset) * dt;
            focus = target + (offset + change) * decay;
            velocity = (velocity - RESPONSE * change) * decay;
        }
    }

    Slot slot(int i) {
        return slots[i];
    }

    boolean visible() {
        return showing || progress > 0;
    }

    void open(long now) {
        advance(now);
        if (progress == 0) {
            for (Slot slot : slots) slot.focus = slot.velocity = 0;
        }
        showing = true;
    }

    void close(long now) {
        advance(now);
        showing = false;
    }

    void reset() {
        showing = false;
        progress = 0;
    }

    private double advance(long now) {
        double dt = Math.max(0, (now - lastFrame) * 1e-9);
        lastFrame = now;
        progress = showing ? Math.min(1, progress + dt / OPEN_SECONDS) : Math.max(0, progress - dt / CLOSE_SECONDS);
        return dt;
    }

    boolean update(long now, int count, double cursor) {
        double dt = advance(now);
        if (progress <= 0 || count == 0) return false;
        if (count != slots.length) {
            slots = new Slot[count];
            for (int i = 0; i < count; i++) slots[i] = new Slot();
        }
        double decay = Math.exp(-RESPONSE * dt);
        double time = now * 1e-9;
        double remaining = 1 - progress;
        double reveal = 1 - remaining * remaining * remaining;
        double amplitude = count > 9 ? 0.55 : 1;
        int selected = WheelLayout.index(count, cursor);
        for (int i = 0; i < count; i++) {
            Slot slot = slots[i];
            double target = 0;
            if (selected >= 0) {
                double distance = Math.abs(i - cursor);
                distance = Math.min(distance, count - distance);
                double proximity = Math.max(0, 1 - distance * distance * 0.5);
                target = count <= 2 ? (i == selected ? 1 : 0) : 0.8 * proximity * proximity + (i == selected ? 0.2 : 0);
            }
            slot.approach(target, dt, decay);
            double angle = WheelLayout.angle(count, i);
            double phase = i * 2.4;
            double drift = amplitude * (1 - 0.68 * slot.focus);
            double lift = 4.2 * slot.focus * amplitude - 8 * remaining * remaining;
            slot.x = (float) (WheelLayout.x(count, i) + Math.sin(angle) * lift + 0.62 * drift * Math.sin(time * 1.67 + phase));
            slot.y = (float) (WheelLayout.y(count, i) - Math.cos(angle) * lift + 1.26 * drift * Math.sin(time * 2.08 + phase));
            slot.scale = (float) (reveal * (1 + 0.125 * amplitude * slot.focus));
        }
        return true;
    }
}
