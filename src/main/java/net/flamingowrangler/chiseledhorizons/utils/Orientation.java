package net.flamingowrangler.chiseledhorizons.utils;

import net.minecraft.core.Direction;

import java.util.EnumMap;

import static net.minecraft.core.Direction.*;

public enum Orientation {

    DOWN_DOWN(DOWN, DOWN),
    UP_DOWN(UP, DOWN),
    NORTH_DOWN(NORTH, DOWN),
    SOUTH_DOWN(SOUTH, DOWN),
    WEST_DOWN(WEST, DOWN),
    EAST_DOWN(EAST, DOWN),
    DOWN_UP(DOWN, UP),
    UP_UP(UP, UP),
    NORTH_UP(NORTH, UP),
    SOUTH_UP(SOUTH, UP),
    WEST_UP(WEST, UP),
    EAST_UP(EAST, UP),
    DOWN_NORTH(DOWN, NORTH),
    UP_NORTH(UP, NORTH),
    NORTH_NORTH(NORTH, NORTH),
    SOUTH_NORTH(SOUTH, NORTH),
    WEST_NORTH(WEST, NORTH),
    EAST_NORTH(EAST, NORTH),
    DOWN_SOUTH(DOWN, SOUTH),
    UP_SOUTH(UP, SOUTH),
    NORTH_SOUTH(NORTH, SOUTH),
    SOUTH_SOUTH(SOUTH, SOUTH),
    WEST_SOUTH(WEST, SOUTH),
    EAST_SOUTH(EAST, SOUTH),
    DOWN_WEST(DOWN, WEST),
    UP_WEST(UP, WEST),
    NORTH_WEST(NORTH, WEST),
    SOUTH_WEST(SOUTH, WEST),
    WEST_WEST(WEST, WEST),
    EAST_WEST(EAST, WEST),
    DOWN_EAST(DOWN, EAST),
    UP_EAST(UP, EAST),
    NORTH_EAST(NORTH, EAST),
    SOUTH_EAST(SOUTH, EAST),
    WEST_EAST(WEST, EAST),
    EAST_EAST(EAST, EAST);

    public final Direction a, b;

    Orientation(Direction a, Direction b) {
        this.a = a;
        this.b = b;
    }

    private static final EnumMap<Direction, EnumMap<Direction, Orientation>> ORIENTATIONS = new EnumMap<>(Direction.class);

    static {
        for (Orientation o : values()) {
            ORIENTATIONS.computeIfAbsent(o.a, x -> new EnumMap<>(Direction.class)).put(o.b, o);
        }
    }

    public static Orientation getOrientation(Direction a, Direction b) {

        return ORIENTATIONS.get(a).get(b);
    }

    public Direction getA() {
        return a;
    }

    public Direction getB() {
        return b;
    }

    public Orientation withAB(Direction a, Direction b) {
        return getOrientation(a, b);
    }
}