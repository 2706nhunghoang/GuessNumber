package com.test.game.model.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BuyTurnsResponse {
    String message;
    int turnsAdded;
    int currentTurns;
    int currentScore;
}
