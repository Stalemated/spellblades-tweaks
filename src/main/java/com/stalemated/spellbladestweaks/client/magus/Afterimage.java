package com.stalemated.spellbladestweaks.client.magus;

import java.util.List;
import java.util.stream.IntStream;

public record Afterimage(int position, double brightness) {
    public static List<Afterimage> of(int positionCount) {
        return IntStream.range(0, positionCount)
                .filter(position -> position % 2 == 0)
                .mapToObj(position -> new Afterimage(position, 1.0 - 0.1 * (4 - (double) position / 2)))
                .toList();
    }

    public int light(int packedLight) {
        return (int) (packedLight * brightness);
    }
}
