package io.github.Leerv474.hotel_service.domain.amenity;

import io.github.Leerv474.hotel_service.util.types.ID;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Amenity {
    private ID id;
    private String name;
    private AmenityCategory category;
    private boolean isRemoved;
}
