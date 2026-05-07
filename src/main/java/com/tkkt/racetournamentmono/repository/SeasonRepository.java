package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.Season;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeasonRepository extends JpaRepository<Season, Long> {

    List<Season> findByTournament_Id(Long tournamentId);
}
