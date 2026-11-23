package io.github.nikromaniuk.proc_blossom.common.util;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

// NOTE: After JDK28 out -> value record
@Embeddable
public record Position3(
        @Column(name = "pos_x", nullable = false) double x,
        @Column(name = "pos_y", nullable = false) double y,
        @Column(name = "pos_z", nullable = false) double z
) {
    public static final Position3 ZERO = new Position3(0.0, 0.0, 0.0);

    // ============
    // CONSTRUCTORS
    // ============

    public Position3
    {
        validateCoordinate("x", x);
        validateCoordinate("y", y);
        validateCoordinate("z", z);
    }

    // ==========
    // PUBLIC API
    // ==========

    public static Position3 of(double x, double y, double z)
    {
        return new Position3(x, y, z);
    }

    public Position3 add(double dx, double dy, double dz)
    {
        return new Position3(x + dx, y + dy, z + dz);
    }

    public Position3 add(Position3 delta)
    {
        Objects.requireNonNull(delta, "Delta must not be null");
        return new Position3(x + delta.x, y + delta.y, z + delta.z);
    }

    public Position3 subtract(Position3 other) {
        Objects.requireNonNull(other, "Other must not be null");
        return new Position3(x - other.x, y - other.y, z - other.z);
    }

    public Position3 scale(double factor)
    {
        return new Position3(x * factor, y * factor, z * factor);
    }

    public Position3 withX(double newX) { return new Position3(newX, y, z); }
    public Position3 withY(double newY) { return new Position3(x, newY, z); }
    public Position3 withZ(double newZ) { return new Position3(x, y, newZ); }

    public double distanceSquaredTo(Position3 other)
    {
        Objects.requireNonNull(other, "Other must not be null");
        double dx = x - other.x;
        double dy = y - other.y;
        double dz = z - other.z;
        return dx * dx + dy * dy + dz * dz;
    }

    public double distanceTo(Position3 other)
    {
        return Math.sqrt(distanceSquaredTo(other));
    }

    // ==============
    // HELPER METHODS
    // ==============

    private static void validateCoordinate(String axis, double value)
    {
        if (!Double.isFinite(value))
        {
            throw new IllegalArgumentException(
                    "Coordinate '%s' must be finite, got: %s".formatted(axis, value)
            );
        }
    }
}
