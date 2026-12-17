package com.play.cards.dto;

import com.play.cards.model.GameSession;
import com.play.cards.model.GameStatus;
import com.play.cards.model.Player;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record GameResponse(

        String gameCode,

        UUID hostId,

        List<Player> players,

        GameStatus status,

        Instant createdAt

) {

    public static GameResponse from(GameSession session) {

        return new GameResponse(
                session.getGameCode(),
                session.getHostId(),
                session.getPlayers(),
                session.getStatus(),
                session.getCreatedAt()
        );
    }
}