package net.yorunina.skillwheeljs.client.ui;

final class WheelLayout {
    private static final int[] RADII = {0, 54, 54, 54, 54, 54, 54, 56, 58, 62, 66, 73, 82};

    static int radius(int count) {
        return count < RADII.length ? RADII[count] : (int) Math.ceil(15 * Math.sqrt(2) / Math.sin(Math.PI / count));
    }

    static double angle(int count, int index) {
        return index * (2 * Math.PI) / count;
    }

    static int x(int count, int index) {
        return (int) Math.round(radius(count) * Math.sin(angle(count, index)));
    }

    static int y(int count, int index) {
        return (int) Math.round(-radius(count) * Math.cos(angle(count, index)));
    }

    static int selected(int count, double dx, double dy) {
        return index(count, cursor(count, dx, dy));
    }

    static double cursor(int count, double dx, double dy) {
        if (count == 0 || dx * dx + dy * dy < 20 * 20) return -1;
        double position = Math.atan2(dx, -dy) * count / (2 * Math.PI);
        return position < 0 ? position + count : position;
    }

    static int index(int count, double cursor) {
        return cursor < 0 ? -1 : (int) Math.round(cursor) % count;
    }
}
