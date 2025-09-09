package com.example.library.shared.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookRequest {
    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Publication year is required")
    @Min(value = 1500, message = "Publication year must be after 1500")
    private Integer publicationYear;

    @NotBlank(message = "Category is required")
    private String category;

    @NotNull(message = "Author id is required")
    private Long authorId;
}
