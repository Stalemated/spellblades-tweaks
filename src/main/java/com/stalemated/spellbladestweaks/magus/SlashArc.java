package com.stalemated.spellbladestweaks.magus;

import com.spellbladenext.items.attacks.Attacks;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.stream.IntStream;

public record SlashArc(float yaw, float pitch) {
    public static final int TICKS = 5;

    private static final int POINTS_PER_TICK = 80;
    private static final int FIRST_STEP = -199;
    private static final double STEPS_PER_RADIAN = 126.96;

    public List<Point> points(int tick, float width, float facing, Vec3 eyes) {
        double turn = Math.toRadians(-(facing + yaw % 360.0F));
        double tilt = Math.toRadians(pitch + 90.0F);
        int firstStep = FIRST_STEP + POINTS_PER_TICK * tick;

        return IntStream.range(0, POINTS_PER_TICK)
                .mapToObj(index -> {
                    double angle = (firstStep + index) / STEPS_PER_RADIAN;
                    double radius = width * (4.5 + 2.0 * Math.sin(20.0 * angle));
                    Vec3 offset = Attacks.rotate(-radius * Math.cos(angle), 0.0, radius * Math.sin(angle), turn, tilt, 0.0);
                    return new Point(eyes.add(offset), index % 2 == 1);
                })
                .toList();
    }

    public record Point(Vec3 position, boolean snowflake) {
    }
}
