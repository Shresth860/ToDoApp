package com.ToDoApp.ToDoApp.Controller;

import com.ToDoApp.ToDoApp.Entity.Task;
import com.ToDoApp.ToDoApp.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;

    // to show all task
    @GetMapping("/All")
    public List<Task> getAll(){
        return taskService.getAll();
    }

    // to show task by there id
    @GetMapping("/id/{id}")
    public ResponseEntity<Task> getById(@PathVariable String id) {
        return taskService.getById(id)
                .map(task -> ResponseEntity.ok(task))
                .orElse(ResponseEntity.notFound().build());
    }
    // to show task by title
    @GetMapping("/title/{title}")
    public ResponseEntity<Task> getByTitle(@PathVariable String title){
        return taskService.getByTitle(title)
                .map(task -> ResponseEntity.ok(task))
                .orElse(ResponseEntity.notFound().build());
    }
    // to show task by category
    @GetMapping("/category/{category}")
    public Optional<Task> findByCategory(@PathVariable String category){
        return taskService.findByCategory(category);
    }
    // to show task by status
    @GetMapping("/status/{status}")
    public Optional<Task> findByStatus(@PathVariable String status){
        return taskService.findByStatus(status);
    }

    // to create a task
    @PostMapping("/create")
    public Task AddTask(@RequestBody Task task){
        return taskService.AddTask(task);
    }
    // to update task
    @PutMapping("/update/{id}")
    public Task updateTask(@PathVariable String id, @RequestBody Task updatedTask) {
        return taskService.updateTask(id, updatedTask);
    }

    // to delete task
    @DeleteMapping("/delete/{id}")
    public boolean deleteTask(@PathVariable String id){
        return  taskService.deleteTask(id);
    }
}
