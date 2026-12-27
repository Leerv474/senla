package io.github.Leerv474.hotel_service.services.room.repository.models;

import io.github.Leerv474.hotel_service.domain.room.bed.BedConfiguration;
import io.github.Leerv474.hotel_service.domain.room.livingSpace.LivingSpaceConfiguration;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Entity
@Table(
        name = "rooms",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"hotel_id", "number"}
        )
)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RoomEntity {
    @Id
    private UUID id;

    @Column(name = "hotel_id", nullable = false)
    private UUID hotelId;

    @Column(name = "number", nullable = false)
    private String number;

    @Column(name = "livingSpaceArea", nullable = false)
    private BigDecimal livingSpaceArea;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name="bed_configuration", nullable = false)
    private List<BedConfiguration> beds;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name="living_space_configuration", nullable = false)
    private List<LivingSpaceConfiguration> livingSpaces;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name="amenity_ids", nullable = false, columnDefinition = "uuid[]")
    private UUID[] amenityIds;

    @Column(name = "max_occupancy", nullable = false)
    private int maxOccupancy;

    @Column(name = "price", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "is_removed", nullable = false)
    private boolean isRemoved;
}