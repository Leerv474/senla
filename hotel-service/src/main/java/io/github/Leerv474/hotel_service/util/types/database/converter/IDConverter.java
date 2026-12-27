package io.github.Leerv474.hotel_service.util.types.database.converter;

import io.github.Leerv474.hotel_service.util.types.ID;
import io.github.Leerv474.hotel_service.util.types.SquareMeter;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.math.BigDecimal;
import java.util.UUID;

@Converter(autoApply = true)
public class IDConverter implements AttributeConverter<ID, UUID> {
    @Override
    public UUID convertToDatabaseColumn(ID value) {
        return value == null ? null : value.value();
    }

    @Override
    public ID convertToEntityAttribute(UUID value) {
        return value == null ? null : new ID(value);
    }
}