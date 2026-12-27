package io.github.Leerv474.hotel_service.domain.room;

import lombok.AllArgsConstructor;
import lombok.Getter;
import io.github.Leerv474.hotel_service.domain.room.bed.BedConfiguration;
import io.github.Leerv474.hotel_service.domain.room.livingSpace.LivingSpaceConfiguration;
import io.github.Leerv474.hotel_service.util.types.ID;
import io.github.Leerv474.hotel_service.util.types.SquareMeter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Getter
@AllArgsConstructor
public class Room {
    private ID id;
    private ID hotelId;

    private String number;
    private SquareMeter livingSpaceArea;

    private List<BedConfiguration> beds;
    private List<LivingSpaceConfiguration> livingSpaces;
    private Set<ID> amenityIds;

    private int maxOccupancy;

    private BigDecimal price;
    private boolean isRemoved;
}
