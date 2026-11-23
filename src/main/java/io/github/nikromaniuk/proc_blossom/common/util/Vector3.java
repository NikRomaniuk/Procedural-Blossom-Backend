package io.github.nikromaniuk.proc_blossom.common.util;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

// NOTE: After JDK28 out -> value record
@Embeddable
public record Vector3(
        @Column(name = "vec_x", nullable = false) double x,
        @Column(name = "vec_y", nullable = false) double y,
        @Column(name = "vec_z", nullable = false) double z
) {
    public static final Vector3 ZERO = new Vector3(0.0, 0.0, 0.0);

    // ============
    // CONSTRUCTORS
    // ============

    public Vector3
    {
        validateCoordinate("x", x);
        validateCoordinate("y", y);
        validateCoordinate("z", z);
    }

    // ==========
    // PUBLIC API
    // ==========

    public static Vector3 of(double x, double y, double z)
    {
        return new Vector3(x, y, z);
    }

    public Vector3 add(double dx, double dy, double dz)
    {
        return new Vector3(x + dx, y + dy, z + dz);
    }

    public Vector3 add(Vector3 other)
    {
        Objects.requireNonNull(other, "Other must not be null");
        return new Vector3(x + other.x, y + other.y, z + other.z);
    }

    public Vector3 subtract(Vector3 other)
    {
        Objects.requireNonNull(other, "Other must not be null");
        return new Vector3(x - other.x, y - other.y, z - other.z);
    }

    public Vector3 negate()
    {
        return new Vector3(-x, -y, -z);
    }

    public Vector3 scale(double factor)
    {
        return new Vector3(x * factor, y * factor, z * factor);
    }

    public Vector3 withX(double newX) { return new Vector3(newX, y, z); }
    public Vector3 withY(double newY) { return new Vector3(x, newY, z); }
    public Vector3 withZ(double newZ) { return new Vector3(x, y, newZ); }

    public double dot(Vector3 other)
    {
        Objects.requireNonNull(other, "Other must not be null");
        return x * other.x + y * other.y + z * other.z;
    }

    public Vector3 cross(Vector3 other)
    {
        Objects.requireNonNull(other, "Other must not be null");
        double cx = y * other.z - z * other.y;
        double cy = z * other.x - x * other.z;
        double cz = x * other.y - y * other.x;
        return new Vector3(cx, cy, cz);
    }

    public double lengthSquared()
    {
        return x * x + y * y + z * z;
    }

    public double length()
    {
        return Math.sqrt(lengthSquared());
    }

    public Vector3 normalize()
    {
        double lenSq = lengthSquared();
        if (lenSq == 0.0)
        {
            throw new ArithmeticException("Cannot normalize zero vector");
        }
        double invLen = 1.0 / Math.sqrt(lenSq);
        return new Vector3(x * invLen, y * invLen, z * invLen);
    }

    public Vector3 lerp(Vector3 target, double alpha)
    {
        Objects.requireNonNull(target, "Target must not be null");
        return new Vector3(
                x + (target.x - x) * alpha,
                y + (target.y - y) * alpha,
                z + (target.z - z) * alpha
        );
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
