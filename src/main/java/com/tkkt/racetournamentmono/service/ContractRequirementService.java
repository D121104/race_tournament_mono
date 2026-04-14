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

    @Transactional(readOnly = true)
    public ContractRequirement getRequirementById(Long id) {
        return contractRequirementRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CONTRACT_REQUIREMENT_NOT_FOUND));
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

    @Transactional
    public ContractRequirement updateRequirement(Long id, UpdateContractRequirementRequest request) {
        ContractRequirement requirement = contractRequirementRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CONTRACT_REQUIREMENT_NOT_FOUND));

        if (request.getRequirementName() != null) {
            requirement.setRequirementName(request.getRequirementName());
        }
        if (request.getDescription() != null) {
            requirement.setDescription(request.getDescription());
        }
        if (request.getCategory() != null) {
            requirement.setCategory(request.getCategory());
        }

        return contractRequirementRepository.save(requirement);
    }

    @Transactional
    public ContractRequirement deleteRequirement(Long id) {
        ContractRequirement requirement = contractRequirementRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CONTRACT_REQUIREMENT_NOT_FOUND));
        contractRequirementRepository.delete(requirement);
        return requirement;
    }
}
