package com.nuclear.TodosAppSecurityFilter.todos;

import com.nuclear.TodosAppSecurityFilter.todos.exceptions.TodoNotFoundException;
import com.nuclear.TodosAppSecurityFilter.todos.web.PagedResult;
import com.nuclear.TodosAppSecurityFilter.todos.web.dto.TodoCreateRequest;
import com.nuclear.TodosAppSecurityFilter.todos.web.dto.TodoResponse;
import com.nuclear.TodosAppSecurityFilter.todos.web.dto.TodoUpdateRequest;
import com.nuclear.TodosAppSecurityFilter.util.SecurityUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class TodoService {
    private static final Logger log = LoggerFactory.getLogger(TodoService.class);
    private static final int PAGE_SIZE = 5;
    final private TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Transactional(readOnly = false)
    public TodoResponse createTodo(TodoCreateRequest createRequest) {
        log.info("Creating todo");
        TodoEntity newTodo = createRequest.toTodoEntity(SecurityUtil.getCurrentUsername());
        newTodo = todoRepository.save(newTodo);
        return TodoResponse.fromTodoEntity(newTodo);
    }

    @Transactional(readOnly = false)
    public void deleteUsersTodo(Long id) {
        log.info("Deleting todo {}", id);
        todoRepository.deleteUsersTodoById(id, SecurityUtil.getCurrentUsername());
    }

    @Transactional(readOnly = false)
    public TodoResponse updateUsersTodo(Long id, TodoUpdateRequest updateRequest) {
        log.info("Updating todo {}", id);
        Optional<TodoEntity> todoOptional = todoRepository.findById(id);
        if (todoOptional.isEmpty()) throw new TodoNotFoundException("Todo with id " + id + " not found.");
        TodoEntity todo = todoOptional.get();
        todo.setTitle(updateRequest.title());
        todo.setDescription(updateRequest.description());
        todo.setUpdatedAt(LocalDateTime.now());
        todo = todoRepository.save(todo);
        return TodoResponse.fromTodoEntity(todo);
    }

    public PagedResult<TodoResponse> getUsersTodo(int pageNo) {
        Sort sort = Sort.by("updatedAt").descending();
        pageNo = pageNo <= 1 ? 0 : pageNo - 1;
        PageRequest pageRequest = PageRequest.of(pageNo, PAGE_SIZE, sort);
        String user = SecurityUtil.getCurrentUsername();
        log.info("Getting todos of user: {}", user);
        Page<TodoResponse> page = todoRepository.findByOwner(user, pageRequest).map(TodoResponse::fromTodoEntity);

        return new PagedResult<TodoResponse>(page.getContent(),
                                             page.getTotalElements(),
                                             page.getNumber() + 1,
                                             page.getTotalPages(),
                                             page.isFirst(),
                                             page.isLast(),
                                             page.hasNext(),
                                             page.hasPrevious());
    }

    public TodoResponse getUsersTodoById(Long id) {
        String user = SecurityUtil.getCurrentUsername();
        log.info("Getting todo of id: {}", id);
        Optional<TodoEntity> todoOptional = todoRepository.findTodoByIdAndOwner(id, user);
        if (todoOptional.isEmpty()) throw new TodoNotFoundException("Todo with id " + id + " not found.");
        return TodoResponse.fromTodoEntity(todoOptional.get());
    }
}
