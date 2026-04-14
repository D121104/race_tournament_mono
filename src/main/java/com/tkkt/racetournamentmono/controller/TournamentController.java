package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.dto.request.CreateTournamentRequest;
import com.tkkt.racetournamentmono.dto.request.UpdateTournamentRequest;
import com.tkkt.racetournamentmono.entity.Tournament;
import com.tkkt.racetournamentmono.service.TournamentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/tournaments")
public class TournamentController {

    private final TournamentService tournamentService;

    @PostMapping("create-tournament")
    public ApiResponse<Tournament> createTournament(@Valid @RequestBody CreateTournamentRequest createTournamentRequest) {
        return ApiResponse.<Tournament>builder()
                .code(201)
                .message("")
                .result(tournamentService.createTournament(createTournamentRequest))
                .build();
    }

    @GetMapping("{tournamentId}")
    public ApiResponse<Tournament> getTournamentById(@PathVariable("tournamentId") Long tournamentId) {
        return ApiResponse.<Tournament>builder()
                .code(201)
                .message("")
                .result(tournamentService.getTournamentById(tournamentId))
                .build();
    }

    @GetMapping
    public ApiResponse<Page<Tournament>> getAllTournaments(@PageableDefault(size = 10) Pageable pageable) {
        return ApiResponse.<Page<Tournament>>builder()
                .code(201)
                .message("")
                .result(tournamentService.getAllTournaments(pageable))
                .build();
    }

    @GetMapping("all")
    public ApiResponse<List<Tournament>> getAllTournament() {
        return ApiResponse.<List<Tournament>>builder()
                .code(201)
                .message("")
                .result(tournamentService.getAllTournaments())
                .build();
    }

    @PostMapping("update-tournament/{tournamentId}")
    public ApiResponse<Tournament> updateTournamentById(
            @PathVariable("tournamentId") Long tournamentId,
            @RequestBody UpdateTournamentRequest updateTournamentRequest) {
        return ApiResponse.<Tournament>builder()
                .code(200)
                .message("")
                .result(tournamentService.updateTournamentById(tournamentId, updateTournamentRequest))
                .build();
    }

    @DeleteMapping("{tournamentId}")
    public ApiResponse<Tournament> deleteTournamentById(@PathVariable("tournamentId") Long tournamentId) {
        return ApiResponse.<Tournament>builder()
                .code(200)
                .message("")
                .result(tournamentService.deleteTournamentById(tournamentId))
                .build();
    }
}
