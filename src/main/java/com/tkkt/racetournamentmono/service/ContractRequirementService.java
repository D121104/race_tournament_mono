package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.dto.request.contract_requirement.CreateContractRequirementRequest;
import com.tkkt.racetournamentmono.dto.request.contract_requirement.UpdateContractRequirementRequest;
import com.tkkt.racetournamentmono.entity.ContractRequirement;
import com.tkkt.racetournamentmono.exception.AppException;
import com.tkkt.racetournamentmono.exception.ErrorCode;
import com.tkkt.racetournamentmono.repository.ContractRequirementRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class ContractRequirementService {

    private final ContractRequirementRepository contractRequirementRepository;

    @Transactional(readOnly = true)
    public List<ContractRequirement> getAllRequirements() {
        return contractRequirementRepository.findAll();
    }


    @Transactional
    public ContractRequirement createRequirement(CreateContractRequirementRequest request) {
        ContractRequirement requirement = ContractRequirement.builder()
                .requirementName(request.getRequirementName())
                .description(request.getDescription())
                .category(request.getCategory())
                .build();
        return contractRequirementRepository.save(requirement);
    }

}
