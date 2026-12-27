package io.github.Leerv474.hotel_service.domain.reservation;

import io.github.Leerv474.hotel_service.util.types.ID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@AllArgsConstructor
@Getter
public class Reservation {
    private ID id;
    private ReservationStatus status;
    private ReservationStep.Reserved reservedStep;
    @NonNull
    private Optional<ReservationStep.CheckedIn> checkedIn;

    @NonNull
    private Optional<ReservationStep.CheckedOut> checkedOut;

    @NonNull
    private Optional<ReservationStep.Cancelled> cancelled;

    @NonNull
    private Optional<ReservationStep.Completed> completed;
    private ID roomId;
    private ReservationGuest guest;
    private int guestCount;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private BigDecimal price;
}
