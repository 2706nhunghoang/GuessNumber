package com.test.game.controller;

import com.test.game.model.dto.request.GuessRequest;
import com.test.game.model.dto.request.UserCreateRequest;
import com.test.game.model.dto.response.*;
import com.test.game.service.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
@FieldDefaults(level =  AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserService userService;

    @PostMapping("/register")
    ApiResponse<RegisterResponse> createUser(@RequestBody @Valid UserCreateRequest request) {
        return ApiResponse.<RegisterResponse>builder()
                .result(userService.createUser(request))
                .build();
    }

    @GetMapping("/me")
    ApiResponse<GameStatsResponse> loadGameStats() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return ApiResponse.<GameStatsResponse>builder()
                .result(userService.getGameStats(authentication.getName()))
                .build();
    }

    @PostMapping("/guess")
    ApiResponse<GameResponse> guessNumber(@RequestBody @Valid GuessRequest request) {
        int guessNumber = request.getGuess();
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return ApiResponse.<GameResponse>builder()
                .result(userService.processGuess(guessNumber, authentication.getName()))
                .build();
    }

    @PostMapping("/buy-turns")
    public ApiResponse<BuyTurnsResponse> buyTurns() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return ApiResponse.<BuyTurnsResponse>builder()
                .result(userService.buyTurns(authentication.getName()))
                .build();
    }

    @GetMapping("/leaderboard")
    ApiResponse<List<LeaderboardResponse>> loadLeaderboard() {
        return ApiResponse.<List<LeaderboardResponse>>builder()
                .result(userService.getLeaderboard())
                .build();
    }
}
