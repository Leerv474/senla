package io.github.Leerv474.hotel_service.domain.hotel;

import io.github.Leerv474.hotel_service.util.types.ID;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Hotel {
    private ID id;
    private String name;
    private String address;
    private int rating;
    private boolean isRemoved;
}
