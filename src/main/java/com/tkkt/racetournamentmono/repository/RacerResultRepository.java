package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.RaceResult;
import com.tkkt.racetournamentmono.entity.Racer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RacerResultRepository extends JpaRepository<RaceResult,  Long> {
    List<RaceResult> findAllByRaceId(Long raceId);
}
