package com.tkkt.racetournamentmono.controller;


import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.dto.request.auth.LogInRequest;
import com.tkkt.racetournamentmono.dto.request.auth.RefreshRequest;
import com.tkkt.racetournamentmono.dto.request.auth.SignUpRequest;
import com.tkkt.racetournamentmono.dto.response.auth.TokenResponse;
import com.tkkt.racetournamentmono.dto.response.user.UserResponse;
import com.tkkt.racetournamentmono.service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/log-in")
    public ApiResponse<UserResponse> logIn(@RequestBody @Valid LogInRequest logInRequest){
        return ApiResponse.<UserResponse>builder()
                .code(200)
                .message("Đăng nhập thành công")
                .result(authService.logIn(logInRequest))
                .build();
    }

    @PostMapping("/sign-up")
    public ApiResponse<UserResponse> signUp(@RequestBody @Valid SignUpRequest signUpRequest){
        return ApiResponse.<UserResponse>builder()
                .code(200)
                .message("Đăng kí thành công")
                .result(authService.signUp(signUpRequest))
                .build();
    }

    @PostMapping("/refresh")
    public ApiResponse<TokenResponse> refresh(@RequestBody RefreshRequest refreshRequest) {
        return ApiResponse.<TokenResponse>builder()
                .code(200)
                .message("Cấp token mới thành công")
                .result(authService.refreshToken(refreshRequest))
                .build();
    }


}
