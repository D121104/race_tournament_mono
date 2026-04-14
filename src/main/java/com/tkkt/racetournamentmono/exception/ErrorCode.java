package com.tkkt.racetournamentmono.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_KEY(1001, "Invalid request data", HttpStatus.BAD_REQUEST),
    NOT_FOUND_RACE(1002, "Race not found", HttpStatus.NOT_FOUND),
    SEASON_NOT_FOUND(1003, "Season not found", HttpStatus.NOT_FOUND),
    TOURNAMENT_NOT_FOUND(1004, "Tournament not found", HttpStatus.NOT_FOUND),
    RACER_NOT_FOUND(1005, "Racer not found", HttpStatus.NOT_FOUND),
    RACER_RESULT_NOT_FOUND(1006, "Racer result not found", HttpStatus.NOT_FOUND),
    SPONSOR_NOT_FOUND(1007, "Sponsor not found", HttpStatus.NOT_FOUND),
    SPONSOR_CONTRACT_NOT_FOUND(1008, "Sponsor contract not found", HttpStatus.NOT_FOUND),
    CONTRACT_REQUIREMENT_NOT_FOUND(1009, "Contract requirement not found", HttpStatus.NOT_FOUND),
    USER_NOT_EXISTED(1010, "User not existed", HttpStatus.NOT_FOUND),
    USER_EXISTED(1011, "User already existed", HttpStatus.CONFLICT),
    REFRESH_TOKEN_EXPIRED(1012, "Refresh token expired", HttpStatus.UNAUTHORIZED),
    INCORRECT_PASSWORD(1013, "Incorrect password", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1014, "Unauthorized", HttpStatus.UNAUTHORIZED),
    ACCESS_TOKEN_EXPIRED(1015, "Access token expired", HttpStatus.UNAUTHORIZED);

    private final int code;
    private final String message;
    private final HttpStatus statusCode;
}
