package com.play.cards.model;

import java.util.UUID;

public record Player(
        UUID playerId,
        String playerName
) {
    public Player(String playerName) {
        this(UUID.randomUUID(), playerName);
    }
}