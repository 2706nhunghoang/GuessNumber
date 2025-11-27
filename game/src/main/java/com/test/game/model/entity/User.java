package com.test.game.model.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(
        name = "user",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "user_username", name = "UQ_USER_USERNAME"),
                @UniqueConstraint(columnNames = "user_email", name = "UQ_USER_EMAIL")
        }
)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "user_username", length = 50)
    private String username;

    @Column(name = "user_email", nullable = false)
    private String email;

    @Column(name = "user_password", nullable = false, columnDefinition = "TEXT")
    private String password;

    @Column(name = "user_fullname")
    private String userFullname;

    @Column(name = "user_score")
    private Integer userScore = 0;

    @Column(name = "user_turns")
    private Integer userTurns = 0;
}
