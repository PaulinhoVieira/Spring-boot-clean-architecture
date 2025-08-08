package code.clean.exemplo.application.usecase;

import java.time.LocalDate;

import code.clean.exemplo.application.dto.TaskRequestDTO;
import code.clean.exemplo.domain.model.Task;
import code.clean.exemplo.domain.model.User;
import code.clean.exemplo.domain.ports.TaskRepositoryPort;
import code.clean.exemplo.domain.service.TaskLimitValidator;

public class CreateTaskUseCase {
    private final TaskRepositoryPort taskRepository;
    private final TaskLimitValidator validator;

    public CreateTaskUseCase(TaskRepositoryPort taskRepository, TaskLimitValidator validator) {
        this.taskRepository = taskRepository;
        this.validator = validator;
    }

    public Task createTask(TaskRequestDTO dto, User user) {
        if (!user.isActive()) {
            throw new IllegalStateException("Usuário inativo não pode criar tarefas.");
        }

        int pendingCount = taskRepository.countPendingTasksByUserId(dto.userId());
        if (validator.hasReachedLimit(pendingCount)) {
            throw new IllegalStateException("Limite de 10 tarefas pendentes atingido.");
        }

        Task task = new Task(
                null,
                dto.userId(),
                dto.description(),
                false,
                LocalDate.now()
        );

        return taskRepository.save(task);
    }
}
