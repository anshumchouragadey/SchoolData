package com.anshum.schooldashboard.school_dashboard.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank
    @Schema(example = "anshum")
    private String Name;

    @Email
    @NotBlank
    @Schema(example ="email")
    private String Email;

    @Size(min = 6 ,max = 15)
    @Schema(example = "Password")
    private String Password;

    @NotBlank
    @Schema(example="Admin")
    private String Role;
}

