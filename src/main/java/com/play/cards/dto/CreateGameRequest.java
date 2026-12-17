package com.play.cards.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateGameRequest(

        @NotBlank(message = "Player name is required")
        @Size(min = 2, max = 20,
                message = "Name must be 2-20 characters")
        String playerName

) {}