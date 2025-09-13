package com.ToDoApp.ToDoApp.Repository;

import com.ToDoApp.ToDoApp.Entity.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepo extends MongoRepository<Task,String> {
    Optional<Task> findByTitle(String title);
    Optional<Task> findByCategory(String category);
    Optional<Task> findByStatus(String status);
}
