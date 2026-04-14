package com.tkkt.racetournamentmono.dto.response.user;

import com.tkkt.racetournamentmono.dto.response.auth.TokenResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserResponse {
    private Long id;
    private String fullName;
    private String username;
    private TokenResponse token;
}
