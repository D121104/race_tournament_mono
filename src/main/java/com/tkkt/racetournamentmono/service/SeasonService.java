package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.entity.Season;
import com.tkkt.racetournamentmono.repository.SeasonRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class SeasonService {

    private final SeasonRepository seasonRepository;

    @Transactional(readOnly = true)
    public List<Season> findAllSeasonByTournamentId(Long tournamentId) {
        return seasonRepository.findByTournament_Id(tournamentId);
    }

}
