package com.games.rps_arena_backend.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.games.rps_arena_backend.dto.GameRequest;
import com.games.rps_arena_backend.dto.GameResponse;
import com.games.rps_arena_backend.service.GameService;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/play")
    public GameResponse playGame(@RequestBody GameRequest request) {
        return gameService.playGame(request);
    }
}