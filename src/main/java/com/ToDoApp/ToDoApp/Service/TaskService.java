package com.ToDoApp.ToDoApp.Service;

import com.ToDoApp.ToDoApp.Entity.Task;
import com.ToDoApp.ToDoApp.Repository.TaskRepo;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Data
public class TaskService {
    @Autowired
    private  TaskRepo taskRepo;

    public  List<Task> getAll() {
        return  taskRepo.findAll();
    }

    public Task AddTask(Task task) {
       return taskRepo.save(task);
    }

    public Task updateTask(String id, Task updatedTask) {
        return taskRepo.findById(id).map(task -> {
            task.setTitle(updatedTask.getTitle());
            task.setStatus(updatedTask.getStatus());
            return taskRepo.save(task);
        }).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }


    public boolean deleteTask(String id) {
       if(taskRepo.existsById(id)){
           taskRepo.deleteById(id);
           return true;
       }
       return false;
    }

    public Optional<Task> getById(String id) {
        return  taskRepo.findById(id);
    }

    public Optional<Task> getByTitle(String title) {
        return taskRepo.findByTitle(title);
    }

    public Optional<Task> findByCategory(String category) {
        return taskRepo.findByCategory(category);
    }

    public Optional<Task> findByStatus(String status) {
        return taskRepo.findByStatus(status);
    }
}
