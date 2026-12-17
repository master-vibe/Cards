package com.play.cards.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.*;

@Getter
public class GameSession {

    private final String gameCode;

    private final UUID hostId;

    private final Map<UUID, Player> players =
            new LinkedHashMap<>();

    private final Instant createdAt;

    @Setter
    private GameStatus status;

    public GameSession(String gameCode, Player host) {

        this.gameCode = gameCode;
        this.hostId = host.playerId();

        this.players.put(host.playerId(), host);

        this.createdAt = Instant.now();

        this.status = GameStatus.WAITING;
    }

    public synchronized void addPlayer(Player player) {

        if (status != GameStatus.WAITING) {
            throw new IllegalStateException(
                    "Game has already started"
            );
        }

        if (players.size() >= 10) {
            throw new IllegalStateException(
                    "Game is full"
            );
        }

        players.put(player.playerId(), player);
    }

    public synchronized List<Player> getPlayers() {
        return List.copyOf(players.values());
    }
}