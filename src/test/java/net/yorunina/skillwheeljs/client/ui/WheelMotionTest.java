package net.yorunina.skillwheeljs.client.ui;

final class WheelMotionTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    static void run() {
        WheelMotion m = new WheelMotion();
        m.open(0);
        check(m.update(50_000_000, 6, -1));
        check(m.slot(0).scale > 0.5 && m.slot(0).scale < 1);
        m.update(200_000_000, 6, -1);
        check(m.slot(0).scale == 1);
        double min = 0, max = 0;
        for (int frame = 0; frame <= 240; frame++) {
            m.update(200_000_000L + frame * 1_000_000_000L / 60, 6, -1);
            double dy = m.slot(0).y + WheelLayout.radius(6);
            min = Math.min(min, dy);
            max = Math.max(max, dy);
            check(Math.abs(m.slot(0).x) < 1 && Math.abs(dy) < 1.6);
        }
        check(max - min > 1.8);
        m.update(4_216_000_000L, 6, 0);
        check(m.slot(0).scale > 1 && m.slot(0).scale < 1.08);
        m.update(4_550_000_000L, 6, 0);
        check(m.slot(0).scale > 1.11 && m.slot(0).scale < 1.16);
        check(m.slot(0).y < -57 && m.slot(0).y > -60);
        check(m.slot(1).scale > 1 && m.slot(1).scale < 1.05);
        check(m.slot(1).scale == m.slot(5).scale && m.slot(3).scale == 1);
        double neighbor = m.slot(1).scale;
        m.update(4_750_000_000L, 6, 0.35);
        check(m.slot(1).scale > neighbor);
        m.update(4_766_000_000L, 6, 2);
        check(m.slot(0).scale > 1.06 && m.slot(2).scale > 1);
        check(WheelLayout.selected(6, WheelLayout.x(6, 2), WheelLayout.y(6, 2)) == 2);
        m.close(4_766_000_000L);
        check(m.update(4_826_000_000L, 6, -1));
        float partial = m.slot(3).scale;
        m.open(4_826_000_000L);
        m.update(4_826_000_000L, 6, -1);
        check(m.slot(3).scale == partial);
        m.update(4_990_000_000L, 3, -1);
        check(m.slot(0).scale == 1);
        m.close(5_000_000_000L);
        check(!m.update(5_130_000_000L, 3, -1));
        check(!m.visible());
        float reference = sample(30);
        for (int fps : new int[]{60, 120, 240}) check(Math.abs(sample(fps) - reference) < 0.00001);
        System.out.println("PASS wheel motion: drift, focus, quick switch, reopen, count change and 30..240 fps");
    }

    private static float sample(int fps) {
        WheelMotion m = new WheelMotion();
        m.open(0);
        m.update(200_000_000L, 5, -1);
        for (int i = 1; i <= fps / 10; i++) m.update(200_000_000L + i * 1_000_000_000L / fps, 5, 0);
        return m.slot(0).scale;
    }
}
