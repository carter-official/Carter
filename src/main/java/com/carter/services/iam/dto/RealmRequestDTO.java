package com.carter.services.iam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;

@Data
public class RealmRequestDTO {

    @NotBlank
    @Pattern(regexp = "[a-z0-9][a-z0-9-]{0,79}")
    private String realmKey;

    @NotBlank
    @Size(max = 160)
    private String displayName;

    @Size(max = 2000)
    private String description;
}