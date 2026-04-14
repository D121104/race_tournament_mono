package com.tkkt.racetournamentmono.entity;

import com.tkkt.racetournamentmono.common.SponsorContractStatus;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "tbl_sponsor_contracts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SponsorContract implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @Column(name = "sponsor_id", nullable = false)
    private Long sponsorId;

    @Column(name = "tournament_id", nullable = false)
    private Long tournamentId;

    @Column(name = "season_id")
    private Long seasonId;

    @Column(name = "contract_value")
    private Double contractValue;

    @Column(name = "start_date")
    private String startDate;

    @Column(name = "end_date")
    private String endDate;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private SponsorContractStatus status;

    @Column(name = "terms", columnDefinition = "TEXT")
    private String terms;
}
