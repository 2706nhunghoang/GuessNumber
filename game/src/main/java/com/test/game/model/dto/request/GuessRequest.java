package com.test.game.model.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GuessRequest {
    @Min(value = 1, message = "Số dự đoán phải từ 1 đến 5")
    @Max(value = 5, message = "Số dự đoán phải từ 1 đến 5")
    int guess;
}
