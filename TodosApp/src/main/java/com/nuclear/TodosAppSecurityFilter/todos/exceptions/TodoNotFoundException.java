package com.nuclear.TodosAppSecurityFilter.todos.exceptions;

public class TodoNotFoundException extends RuntimeException {
    public TodoNotFoundException(String message) {
        super(message);
    }
}
