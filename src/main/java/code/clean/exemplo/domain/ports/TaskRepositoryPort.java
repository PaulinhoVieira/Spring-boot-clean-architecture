package code.clean.exemplo.domain.ports;

import java.util.List;

import code.clean.exemplo.domain.model.Task;

public interface TaskRepositoryPort {
    List<Task> findByUserId(Long userId);
    Task save(Task task);
    int countPendingTasksByUserId(Long userId);
    
} 
