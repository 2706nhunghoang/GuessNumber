package com.test.game.util;

import com.test.game.model.dto.response.GameStatsResponse;
import com.test.game.model.dto.response.LeaderboardResponse;
import com.test.game.model.dto.response.RegisterResponse;
import com.test.game.model.entity.User;

public class EntityMapper {

    public static RegisterResponse maptUserResponse(User user) {
        return new RegisterResponse(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                user.getUserFullname()
        );
    }

    public static GameStatsResponse maptGameStats(User user) {
        return new GameStatsResponse(
                user.getUserId(),
                user.getUserFullname(),
                user.getEmail(),
                user.getUserScore(),
                user.getUserTurns()
        );
    }

}