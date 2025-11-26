package com.amagana.smartLibrary.books.infrastructure.adapters;

import java.util.UUID;

public class UuidMapper {
    public static UUID toUuid(Long value) {
        if (value == null) {
            return null;
        }
        // Exemple : transformation d’un Long en UUID pseudo-dérivé
        return new UUID(value, value);
    }
}
