package io.github.Leerv474.hotel_service.util.types;

import java.math.BigDecimal;

public record Millimeter(BigDecimal value) {
    public static Millimeter of(double value) {
        return new Millimeter(value);
    }
}
