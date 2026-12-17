package com.play.cards.service;

import com.play.cards.dto.GameEvent;
import com.play.cards.dto.GameResponse;
import com.play.cards.model.GameSession;
import com.play.cards.model.Player;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class GameSessionService {

    private final ConcurrentMap<String, GameSession> sessions =
            new ConcurrentHashMap<>();

    private final SimpMessagingTemplate messagingTemplate;

    private static final String CHARACTERS =
            "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    private static final SecureRandom RANDOM =
            new SecureRandom();

    public GameSessionService(
            SimpMessagingTemplate messagingTemplate) {

        this.messagingTemplate = messagingTemplate;
    }

    public GameResponse createGame(String playerName) {

        Player host = new Player(playerName);

        GameSession session;

        while (true) {

            String gameCode = generateGameCode();

            session = new GameSession(gameCode, host);

            if (sessions.putIfAbsent(gameCode, session) == null) {
                break;
            }
        }

        return GameResponse.from(session);
    }

    public GameResponse joinGame(
            String gameCode,
            String playerName) {

        GameSession session = getSession(gameCode);

        Player player = new Player(playerName);

        session.addPlayer(player);

        GameResponse response =
                GameResponse.from(session);

        GameEvent event = new GameEvent(
                "PLAYER_JOINED",
                player.playerName() + " joined the game",
                response
        );

        broadcast(gameCode, event);

        return response;
    }

    public GameResponse getGame(String gameCode) {

        return GameResponse.from(
                getSession(gameCode)
        );
    }

    private GameSession getSession(String gameCode) {

        GameSession session = sessions.get(
                gameCode.toUpperCase()
        );

        if (session == null) {
            throw new IllegalArgumentException(
                    "Game not found: " + gameCode
            );
        }

        return session;
    }

    private String generateGameCode() {

        StringBuilder code = new StringBuilder(6);

        for (int i = 0; i < 6; i++) {

            int index = RANDOM.nextInt(CHARACTERS.length());

            code.append(CHARACTERS.charAt(index));
        }

        return code.toString();
    }

    private void broadcast(
            String gameCode,
            GameEvent event) {

        String destination =
                "/topic/games/" + gameCode;

        messagingTemplate.convertAndSend(
                destination,
                event
        );
    }
}