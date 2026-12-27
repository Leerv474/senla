package io.github.Leerv474.hotel_service.domain.room.livingSpace;

import lombok.AllArgsConstructor;
import lombok.Getter;

public record LivingSpaceConfiguration(
        LivingSpaceType type,
        int quantity
) {
}
