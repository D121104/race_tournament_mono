package com.tkkt.racetournamentmono.service;



import com.tkkt.racetournamentmono.config.TokenHelper;
import com.tkkt.racetournamentmono.dto.request.auth.LogInRequest;
import com.tkkt.racetournamentmono.dto.request.auth.RefreshRequest;
import com.tkkt.racetournamentmono.dto.request.auth.SignUpRequest;
import com.tkkt.racetournamentmono.dto.response.auth.TokenResponse;
import com.tkkt.racetournamentmono.dto.response.user.UserResponse;
import com.tkkt.racetournamentmono.entity.User;
import com.tkkt.racetournamentmono.exception.AppException;
import com.tkkt.racetournamentmono.exception.ErrorCode;
import com.tkkt.racetournamentmono.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.UUID;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserRepository userRepository;

    @Transactional
    public UserResponse signUp(SignUpRequest signUpRequest) {
        if (Boolean.TRUE.equals(userRepository.existsByUsername(signUpRequest.getUsername()))) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }

        signUpRequest.setPassword(BCrypt.hashpw(signUpRequest.getPassword(), BCrypt.gensalt()));
        User user = User.builder()
                .username(signUpRequest.getUsername())
                .password(signUpRequest.getPassword())
                .fullName(signUpRequest.getFullName())
                .dateOfBirth(signUpRequest.getDateOfBirth())
                .role("USER")
                .build();

        userRepository.save(user);

        TokenResponse tokenResponse = TokenResponse.builder()
                .accessToken(TokenHelper.generateAccessToken(user))
                .refreshToken(TokenHelper.generateRefreshToken(user))
                .build();

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .token(tokenResponse)
                .build();
    }

    @Transactional
    public UserResponse logIn(LogInRequest loginRequest) {
        User user = userRepository.findByUsername(loginRequest.getUsername());
        if (Objects.isNull(user)) {
            throw new AppException(ErrorCode.USER_NOT_EXISTED);
        }

        if (!BCrypt.checkpw(loginRequest.getPassword(), user.getPassword())) {
            throw new AppException(ErrorCode.INCORRECT_PASSWORD);
        }

        TokenResponse tokenResponse = TokenResponse.builder()
                .accessToken(TokenHelper.generateAccessToken(user))
                .refreshToken(TokenHelper.generateRefreshToken(user))
                .build();

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .token(tokenResponse)
                .build();
    }

    @Transactional
    public TokenResponse refreshToken(RefreshRequest refreshRequest) {
        if (Boolean.FALSE.equals(TokenHelper.validateRefreshToken(refreshRequest.getRefreshToken()))) {
            throw new AppException(ErrorCode.REFRESH_TOKEN_EXPIRED);
        }

        Long userId = TokenHelper.getUserIdFromToken("Bearer " + refreshRequest.getRefreshToken());

        User user = userRepository.findById(userId).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_EXISTED)
        );

        return TokenResponse.builder()
                .accessToken(TokenHelper.generateAccessToken(user))
                .refreshToken(TokenHelper.generateRefreshToken(user))
                .build();

    }

}
