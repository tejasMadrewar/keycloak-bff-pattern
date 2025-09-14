package com.nuclear.TodosAppSecurityFilter.todos.web.dto;

import jakarta.validation.constraints.NotBlank;

public record TodoUpdateRequest(
        @NotBlank(message = "Title can not be blank.") String title,
        @NotBlank(message = "Description can not be blank.") String description) {
}
