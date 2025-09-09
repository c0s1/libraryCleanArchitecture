package com.example.library.domain.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Author {

    private Long id;
    private String name;
    private String nationality;
    private LocalDate birthDate;
}
