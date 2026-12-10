package ru.mealcard.dto.response.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterAccountResponseDTO {
    @JsonProperty("batchUuid")
    private String batchUuid;

    @JsonProperty("status")
    private String status;
}
