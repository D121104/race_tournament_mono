package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.entity.Race;
import com.tkkt.racetournamentmono.repository.RaceRepository;
import com.tkkt.racetournamentmono.repository.SeasonRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class RaceService {

    private final RaceRepository raceRepository;
    private final SeasonRepository seasonRepository;

    @Transactional(readOnly = true)
    public List<Race> findAllRaceBySeasonId(Long seasonId) {
        return raceRepository.findBySeasonId(seasonId);
    }

}
