package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.Racer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RacerRepository extends JpaRepository<Racer, Long> {
}
