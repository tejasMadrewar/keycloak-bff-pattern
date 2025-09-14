package com.nuclear.TodosAppSecurityFilter.todos.web;

import com.nuclear.TodosAppSecurityFilter.config.RoleSecuredOperationCustomizer;
import com.nuclear.TodosAppSecurityFilter.todos.TodoService;
import com.nuclear.TodosAppSecurityFilter.todos.web.dto.TodoCreateRequest;
import com.nuclear.TodosAppSecurityFilter.todos.web.dto.TodoResponse;
import com.nuclear.TodosAppSecurityFilter.todos.web.dto.TodoUpdateRequest;
import com.nuclear.TodosAppSecurityFilter.util.SecurityUtil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/todos")
public class TodoController {
    final private TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PreAuthorize("isAuthenticated()")
    @RoleSecuredOperationCustomizer.RoleSecured()
    @GetMapping("/hello")
    public String hello() {
        return "Hello, " + SecurityUtil.getCurrentUsername() + " " + SecurityUtil.getCurrentUsersAuthorities()
                .toString() + " !";
    }

    @PreAuthorize("hasRole('USER')")
    @RoleSecuredOperationCustomizer.RoleSecured(roles = {"USER"})
    @PostMapping
    TodoResponse createTodo(@Valid @RequestBody TodoCreateRequest createRequest) {
        return todoService.createTodo(createRequest);
    }

    @PreAuthorize("hasRole('USER')")
    @RoleSecuredOperationCustomizer.RoleSecured(roles = {"USER"})
    @GetMapping
    PagedResult<TodoResponse> getTodos(@RequestParam(name = "page", defaultValue = "1") int pageNo) {
        return todoService.getUsersTodo(pageNo);
    }

    @PreAuthorize("hasRole('USER')")
    @RoleSecuredOperationCustomizer.RoleSecured(roles = {"USER"})
    @GetMapping("/{id}")
    TodoResponse updateTodo(@PathVariable @NotNull Long id) {
        return todoService.getUsersTodoById(id);
    }

    @PreAuthorize("hasRole('USER')")
    @RoleSecuredOperationCustomizer.RoleSecured(roles = {"USER"})
    @PutMapping("/{id}")
    TodoResponse updateTodo(@PathVariable @NotNull Long id, @Valid @RequestBody TodoUpdateRequest todoUpdateRequest) {
        return todoService.updateUsersTodo(id, todoUpdateRequest);
    }

    @PreAuthorize("hasRole('USER')")
    @RoleSecuredOperationCustomizer.RoleSecured(roles = {"USER"})
    @DeleteMapping("/{id}")
    void deleteTodo(@PathVariable @NotNull(message = "Id can not be null.") Long id) {
        todoService.deleteUsersTodo(id);
    }

}
