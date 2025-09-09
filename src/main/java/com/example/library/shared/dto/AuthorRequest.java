package com.example.library.shared.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AuthorRequest {

    @NotBlank(message = "name is required")
    private String name;

    private String nationality;

    @Past(message = "Birth date must be in the past")
    private LocalDate birthDate;
}
