package com.example.tasks.respository;
import com.example.tasks.models.Task;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TaskRepository extends MongoRepository<Task, String> {
    // Basic CRUD methods are inherited automatically
}