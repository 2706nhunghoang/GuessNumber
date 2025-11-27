package com.test.game.model.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GameResponse {
    String message;
    boolean isWin;
    int serverNumber;
    int userNumber;
    int currentScore;
    int remainingTurns;
}
