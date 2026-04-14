package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.ContractRequirementMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractRequirementMappingRepository extends JpaRepository<ContractRequirementMapping, Long> {
    List<ContractRequirementMapping> findAllByContractId(Long contractId);
    List<ContractRequirementMapping> findAllByRequirementId(Long requirementId);
    void deleteAllByContractId(Long contractId);
}
