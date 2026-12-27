package io.github.Leerv474.hotel_service.domain.reservation;

public record ReservationGuest(
    String firstName,
    String lastName,
    String phoneNumber,
    String email
) {
}
