package com.example.library.shared.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class AuthorDto {

    private Long id;
    private String name;
    private String nationality;
    private LocalDate birthDate;
}
