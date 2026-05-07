package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.RacerSeason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RacerSeasonRepository extends JpaRepository<RacerSeason, Long> {
}
