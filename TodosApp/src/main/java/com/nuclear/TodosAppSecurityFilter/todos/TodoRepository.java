package com.nuclear.TodosAppSecurityFilter.todos;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TodoRepository extends JpaRepository<TodoEntity, Long> {

    @Modifying
    @Query("delete from TodoEntity t where t.id = :id and t.owner = :user")
    void deleteUsersTodoById(@Param("id") Long id, @Param("user") String user);

    @Query("select t from TodoEntity t where t.id = :id and t.owner = :user")
    Optional<TodoEntity> findTodoByIdAndOwner(@Param("id") Long id, @Param("user") String user);

    @Query("select t from TodoEntity t where t.owner = :user order by t.updatedAt desc")
    Page<TodoEntity> findByOwner(@Param("user") String user, PageRequest pageRequest);
}
