package com.test_spring_boot.respository;

import com.test_spring_boot.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TodoRespository extends JpaRepository<Todo, Long> {
    Optional <Todo> findFirstByTitle(String title);
    List<Todo> findAllByTitle(String title);

}
