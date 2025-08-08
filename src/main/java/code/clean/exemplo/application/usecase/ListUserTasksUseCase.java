package code.clean.exemplo.application.usecase;

import code.clean.exemplo.application.dto.TaskResponseDTO;
import code.clean.exemplo.domain.model.Task;
import code.clean.exemplo.domain.ports.TaskRepositoryPort;

import java.util.List;
import java.util.stream.Collectors;

public class ListUserTasksUseCase {

    private final TaskRepositoryPort taskRepository;

    public ListUserTasksUseCase(TaskRepositoryPort taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<TaskResponseDTO> listTasks(Long userId) {
        List<Task> tasks = taskRepository.findByUserId(userId);

        return tasks.stream()
                .map(task -> new TaskResponseDTO(
                        task.getId(),
                        task.getDescription(),
                        task.isCompleted(),
                        task.isExpired(),
                        task.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }
}
