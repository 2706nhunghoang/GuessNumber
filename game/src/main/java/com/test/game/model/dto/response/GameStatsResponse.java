package com.test.game.model.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GameStatsResponse {
    Long userId;
    String userFullname;
    String userEmail;
    Integer userScore;
    Integer userTurn;
}
