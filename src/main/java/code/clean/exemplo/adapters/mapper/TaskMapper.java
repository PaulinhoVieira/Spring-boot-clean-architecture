package code.clean.exemplo.adapters.mapper;

import code.clean.exemplo.domain.model.Task;
import code.clean.exemplo.infrastructure.persistence.entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task toDomain(TaskEntity entity) {
        return new Task(
                entity.getId(),
                entity.getUserId(),
                entity.getDescription(),
                entity.isCompleted(),
                entity.getCreatedAt()
        );
    }

    public TaskEntity toEntity(Task task) {
        TaskEntity entity = new TaskEntity();
        entity.setId(task.getId());
        entity.setUserId(task.getUserId());
        entity.setDescription(task.getDescription());
        entity.setCompleted(task.isCompleted());
        entity.setCreatedAt(task.getCreatedAt());
        return entity;
    }
}
