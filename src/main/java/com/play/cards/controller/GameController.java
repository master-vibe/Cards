package com.play.cards.controller;

import com.play.cards.dto.CreateGameRequest;
import com.play.cards.dto.GameResponse;
import com.play.cards.dto.JoinGameRequest;
import com.play.cards.service.GameSessionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/games")
public class GameController {

    private final GameSessionService gameService;

    public GameController(GameSessionService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    public ResponseEntity<GameResponse> createGame(
            @Valid @RequestBody CreateGameRequest request) {

        GameResponse response =
                gameService.createGame(request.playerName());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/{gameCode}/join")
    public ResponseEntity<GameResponse> joinGame(
            @PathVariable String gameCode,
            @Valid @RequestBody JoinGameRequest request) {

        GameResponse response =
                gameService.joinGame(
                        gameCode,
                        request.playerName()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{gameCode}")
    public ResponseEntity<GameResponse> getGame(
            @PathVariable String gameCode) {

        return ResponseEntity.ok(
                gameService.getGame(gameCode)
        );
    }
}