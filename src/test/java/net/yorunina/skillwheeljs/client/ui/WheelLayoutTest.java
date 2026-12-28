package net.yorunina.skillwheeljs.client.ui;

public class WheelLayoutTest {
    public static void main(String[] args) {
        int[][] expected = {{0,-58},{41,-41},{58,0},{41,41},{0,58},{-41,41},{-58,0},{-41,-41}};
        for (int n = 1; n <= 36; n++) {
            int radius = WheelLayout.radius(n);
            check(WheelLayout.selected(n, 0, 0) == -1);
            for (int i = 0; i < n; i++) {
                int x = WheelLayout.x(n, i);
                int y = WheelLayout.y(n, i);
                check(WheelLayout.selected(n, x, y) == i);
                if (n == 8) check(x == expected[i][0] && y == expected[i][1]);
                for (int j = 0; j < i; j++) {
                    check(Math.max(Math.abs(x-WheelLayout.x(n,j)), Math.abs(y-WheelLayout.y(n,j))) >= 28);
                }
                for (int sign : new int[]{-1, 1}) {
                    double angle = (i + .5 + sign * .001) * Math.PI * 2 / n;
                    int hit = WheelLayout.selected(n, radius * Math.sin(angle), -radius * Math.cos(angle));
                    check(hit == (sign < 0 ? i : (i + 1) % n));
                }
            }
        }
        check(WheelLayout.selected(0, 80, 70) == -1);
        WheelMotionTest.run();
        System.out.println("PASS wheel 0..36, center, 8 anchors, separation, both boundary sides");
    }

    private static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }
}
