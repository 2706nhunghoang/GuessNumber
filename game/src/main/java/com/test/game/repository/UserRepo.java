package com.test.game.repository;

import com.test.game.model.entity.User;
import jakarta.persistence.LockModeType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findUserByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u ORDER BY u.userScore DESC")
    List<User> findTopUsers(Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.userTurns = u.userTurns - 1 WHERE u.username = :username AND u.userTurns > 0")
    int deductTurnIfAvailable(String username);

    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.userScore = u.userScore + 1 WHERE u.username = :username")
    void addScore(String username);
}
