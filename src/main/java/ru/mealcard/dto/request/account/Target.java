package ru.mealcard.dto.request.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class Target {
    @NotBlank
    @JsonProperty("jdbcUrl")
    private String jdbcUrl;

    @NotBlank
    @JsonProperty("type")
    private String type;

    @NotEmpty
    @JsonProperty("accounts")
    private List<String> accounts;
}
