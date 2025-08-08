package code.clean.exemplo.infrastructure.persistence.repository;

import java.util.List;
import java.util.stream.Collectors;

import code.clean.exemplo.domain.model.Task;
import code.clean.exemplo.domain.ports.TaskRepositoryPort;
import code.clean.exemplo.infrastructure.persistence.entity.TaskEntity;
import code.clean.exemplo.adapters.mapper.TaskMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaTaskRepository implements TaskRepositoryPort {

    private final SpringDataTaskRepository repository;
    private final TaskMapper mapper;

    public JpaTaskRepository(SpringDataTaskRepository repository, TaskMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<Task> findByUserId(Long userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Task save(Task task) {
        TaskEntity entity = mapper.toEntity(task);
        return mapper.toDomain(repository.save(entity));
    }

    @Override
    public int countPendingTasksByUserId(Long userId) {
        return (int) repository.countByUserIdAndCompletedFalse(userId);
    }
}
