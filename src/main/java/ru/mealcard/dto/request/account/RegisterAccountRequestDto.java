package ru.mealcard.dto.request.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class RegisterAccountRequestDto {
    @NotBlank
    @JsonProperty("batchUuid")
    private String batchUuid;

    @NotBlank
    @JsonProperty("sourceSystem")
    private String sourceSystem;

    @JsonProperty("createdAt")
    private String createdAt;

    @NotEmpty
    @JsonProperty("targets")
    private List<Target> targets;
}
