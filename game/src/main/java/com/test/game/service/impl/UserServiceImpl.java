package com.test.game.service.impl;

import com.test.game.exception.AppException;
import com.test.game.exception.ErrorCode;
import com.test.game.model.dto.request.UserCreateRequest;
import com.test.game.model.dto.response.*;
import com.test.game.model.entity.User;
import com.test.game.repository.UserRepo;
import com.test.game.service.UserService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.test.game.util.EntityMapper.*;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {

    PasswordEncoder passwordEncoder;
    UserRepo userRepo;

    @Override
    public RegisterResponse createUser(UserCreateRequest userRequest) {
        User user = new User();
        if(userRepo.existsByUsername(userRequest.getUsername())) {
            throw new AppException(ErrorCode.USERNAME_ALREADY_TAKEN);
        }
        if(userRepo.existsByEmail(userRequest.getEmail())) {
            throw new AppException(ErrorCode.EMAIL_ALREADY_REGISTERED);
        }
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setUserFullname(userRequest.getFullname());

        return maptUserResponse(userRepo.save(user));
    }

    public GameStatsResponse getGameStats(String username){
        User user = userRepo.findUserByUsername(username)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        return maptGameStats(user);
    }

    public List<LeaderboardResponse> getLeaderboard(){
        List<User> topUsers = userRepo.findTopUsers(PageRequest.of(0, 10));

        List<LeaderboardResponse> response = new ArrayList<>();
        int rank = 1;
        for (User user : topUsers) {
            response.add(new LeaderboardResponse(
                    user.getUserFullname(),
                    user.getUserScore() == null ? 0 : user.getUserScore(),
                    rank++
            ));
        }
        return response;
    }

    @Transactional
    public GameResponse processGuess(int userGuess, String username) {

        int rowsUpdated = userRepo.deductTurnIfAvailable(username);

        if (rowsUpdated == 0) {
            throw new AppException(ErrorCode.OUT_OF_TURNS);
        }

        User user = userRepo.findUserByUsername(username)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        Random random = new Random();
        int chance = random.nextInt(100);

        boolean isWin;
        int serverNumber;

        if (chance < 5) {
            isWin = true;
            serverNumber = userGuess;

            userRepo.addScore(username);

            user.setUserScore(user.getUserScore() + 1);
        } else {
            isWin = false;
            do {
                serverNumber = random.nextInt(5) + 1;
            } while (serverNumber == userGuess);
        }

        String message = isWin ? "Congratulations! You guessed correctly." : "Too bad, better luck next time.";

        return new GameResponse(
                message,
                isWin,
                serverNumber,
                userGuess,
                user.getUserScore(),
                user.getUserTurns()
        );
    }

    @Transactional
    public BuyTurnsResponse buyTurns(String username) {
        User user = userRepo.findUserByUsername(username)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        int turnsToAdd = 5;
        user.setUserTurns(user.getUserTurns() + turnsToAdd);
        userRepo.save(user);
        return new BuyTurnsResponse(
                "Giao dịch thành công! Bạn đã nhận được " + turnsToAdd + " lượt chơi.",
                turnsToAdd,
                user.getUserTurns(),
                user.getUserScore()
        );
    }
}