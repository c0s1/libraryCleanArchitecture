package com.example.library.shared.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BookDto {
    private Long id;
    private String title;
    private Integer publicationYear;
    private String category;
    private AuthorDto author; // anidamos el autor como respuesta
}
