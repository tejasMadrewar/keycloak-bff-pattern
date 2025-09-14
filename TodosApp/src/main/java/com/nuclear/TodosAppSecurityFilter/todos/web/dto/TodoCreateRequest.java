package com.nuclear.TodosAppSecurityFilter.todos.web.dto;

import com.nuclear.TodosAppSecurityFilter.todos.TodoEntity;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record TodoCreateRequest(@NotBlank(message = "Title can not be blank.") String title,
                                @NotBlank(message = "Description can not be blank.") String description) {
    public TodoEntity toTodoEntity(String owner) {
        TodoEntity todo = new TodoEntity();
        todo.setTitle(title);
        todo.setDescription(description);
        todo.setOwner(owner);
        todo.setCreatedAt(LocalDateTime.now());
        todo.setUpdatedAt(LocalDateTime.now());
        return todo;
    }
}
