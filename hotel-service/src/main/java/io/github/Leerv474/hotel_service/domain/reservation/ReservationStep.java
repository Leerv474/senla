package io.github.Leerv474.hotel_service.domain.reservation;

import lombok.Getter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;

public sealed interface ReservationStep {
    Instant reachedAt();

    record Reserved(Instant reachedAt)
            implements ReservationStep {}

    record CheckedIn(Instant reachedAt)
            implements ReservationStep {}

    record CheckedOut(Instant reachedAt)
            implements ReservationStep {}

    record Cancelled(Instant reachedAt, String reason)
            implements ReservationStep {}

    record Completed(Instant reachedAt)
            implements ReservationStep {}
}