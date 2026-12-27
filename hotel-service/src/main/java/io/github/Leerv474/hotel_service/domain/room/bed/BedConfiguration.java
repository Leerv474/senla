package io.github.Leerv474.hotel_service.domain.room.bed;

import lombok.AllArgsConstructor;
import lombok.Getter;

public record BedConfiguration(
    BedKind kind,
    int quantity
) {
};
