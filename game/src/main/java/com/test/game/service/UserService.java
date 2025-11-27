package com.test.game.service;

import com.test.game.model.dto.request.UserCreateRequest;
import com.test.game.model.dto.response.*;

import java.util.List;

public interface UserService {
    RegisterResponse createUser(UserCreateRequest userRequest);
    GameStatsResponse getGameStats(String username);
    List<LeaderboardResponse>  getLeaderboard();
    GameResponse processGuess(int userGuess, String username);
    BuyTurnsResponse buyTurns(String username);
}
