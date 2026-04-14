package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.ContractRequirement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractRequirementRepository extends JpaRepository<ContractRequirement, Long> {
}
