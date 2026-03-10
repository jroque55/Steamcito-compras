package com.Steam.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/games")
public class GamesController {

    @PostMapping("/create")
    public ResponseEntity<?> createGame() {

        return ResponseEntity.ok("Game created successfully");
    }

}
