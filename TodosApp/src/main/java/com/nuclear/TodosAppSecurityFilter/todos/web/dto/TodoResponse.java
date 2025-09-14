package com.nuclear.TodosAppSecurityFilter.todos.web.dto;

import com.nuclear.TodosAppSecurityFilter.todos.TodoEntity;

public record TodoResponse(Long id, String title, String description) {
    static public TodoResponse fromTodoEntity(TodoEntity todo) {
        return new TodoResponse(todo.getId(), todo.getTitle(), todo.getDescription());
    }
}