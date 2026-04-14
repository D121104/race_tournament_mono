package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.entity.Tournament;
import com.tkkt.racetournamentmono.service.TournamentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/tournaments")
public class TournamentController {

    private final TournamentService tournamentService;

    @GetMapping("all")
    public ApiResponse<List<Tournament>> getAllTournament() {
        return ApiResponse.<List<Tournament>>builder()
                .code(201)
                .message("")
                .result(tournamentService.getAllTournaments())
                .build();
    }
}
