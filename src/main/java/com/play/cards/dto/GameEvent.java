package com.play.cards.dto;

public record GameEvent(

        String eventType,

        String message,

        GameResponse game

) {}