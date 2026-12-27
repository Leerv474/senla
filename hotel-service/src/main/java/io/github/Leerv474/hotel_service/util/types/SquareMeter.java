package io.github.Leerv474.hotel_service.util.types;

import java.math.BigDecimal;

public record SquareMeter(BigDecimal value) {
    public static SquareMeter of(BigDecimal value) {
        return new SquareMeter(value);
    }
}
