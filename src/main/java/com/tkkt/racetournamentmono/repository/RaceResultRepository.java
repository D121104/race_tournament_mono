package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.RaceResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RaceResultRepository extends JpaRepository<RaceResult,  Long> {
    List<RaceResult> findAllByRaceId(Long raceId);
}
