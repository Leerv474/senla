package io.github.Leerv474.hotel_service.util.types.database.converter;

import io.github.Leerv474.hotel_service.util.types.SquareMeter;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.math.BigDecimal;

@Converter(autoApply = true)
public class SquareMeterConverter implements AttributeConverter<SquareMeter, BigDecimal> {
    @Override
    public BigDecimal convertToDatabaseColumn(SquareMeter value) {
        return value == null ? null : value.value();
    }

    @Override
    public SquareMeter convertToEntityAttribute(BigDecimal value) {
        return value == null ? null : SquareMeter.of(value);
    }
}