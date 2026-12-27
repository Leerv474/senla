package io.github.Leerv474.hotel_service.util.types;

import java.util.UUID;

public record ID(UUID value) {

    public static ID generate() {
        return new ID(UUID.randomUUID());
    }

    public static ID empty() {
        return new ID(new UUID(0L, 0L));
    }
}
