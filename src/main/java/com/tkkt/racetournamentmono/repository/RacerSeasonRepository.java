package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.RacerSeason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RacerSeasonRepository extends JpaRepository<RacerSeason, Long> {
    List<RacerSeason> findAllBySeasonId(Long seasonId);
    List<RacerSeason> findAllByRacerId(Long racerId);
}
