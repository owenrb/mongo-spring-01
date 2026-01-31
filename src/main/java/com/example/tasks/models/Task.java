package com.example.tasks.models;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "items")
public class Task {
    @Id
    private String id;
    private String description;
    private boolean completed;
}