package com.tkkt.racetournamentmono.dto.response.auth;

import com.tkkt.racetournamentmono.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {
    private Long id;
    private String username;
    private String fullName;
    private String dateOfBirth;
    private String role;

    public static UserProfile fromEntity(User user) {
        if (user == null) {
            return null;
        }

        return UserProfile.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .dateOfBirth(user.getDateOfBirth())
                .role(user.getRole())
                .build();
    }
}
