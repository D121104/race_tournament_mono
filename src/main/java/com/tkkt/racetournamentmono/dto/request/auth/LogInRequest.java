package com.tkkt.racetournamentmono.dto.request.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class LogInRequest {
    @NotBlank(message = "Username không được để trống")
    private String username;
    @NotEmpty(message = "Mật khẩu không được để trống")
    private String password;
}
