package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TournamentRepository extends JpaRepository<Tournament, Long> {
}
