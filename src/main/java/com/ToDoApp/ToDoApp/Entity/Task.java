package com.ToDoApp.ToDoApp.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "ToDoApp")
public class Task {
    @Id
    private  String id;
    private String title;
    private  String status;
    private  String category;
    private String userEmail;

    private LocalDateTime dateTime;   // deadline
    private LocalDateTime reminderAt;  // reminder time
    public Task() {
    }
    public Task(String title , boolean completed , String category) {
        this.title = title;
        this.status =status;
        this.category=category;
    }

    public Task(String title) {
    }


}
