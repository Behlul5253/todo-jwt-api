package com.skillpilots.todojwt.repository;

import com.skillpilots.todojwt.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByOwnerUsername(String ownerUsername);
    Optional<Todo> findByIdAndOwnerUsername(Long id, String ownerUsername);
}
