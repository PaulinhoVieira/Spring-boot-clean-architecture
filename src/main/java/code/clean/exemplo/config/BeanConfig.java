package code.clean.exemplo.config;

import code.clean.exemplo.adapters.mapper.TaskMapper;
import code.clean.exemplo.application.usecase.CreateTaskUseCase;
import code.clean.exemplo.application.usecase.ListUserTasksUseCase;
import code.clean.exemplo.domain.ports.TaskRepositoryPort;
import code.clean.exemplo.domain.service.TaskLimitValidator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public TaskLimitValidator taskLimitValidator() {
        return new TaskLimitValidator();
    }

    @Bean
    public CreateTaskUseCase createTaskUseCase(TaskRepositoryPort repo, TaskLimitValidator validator) {
        return new CreateTaskUseCase(repo, validator);
    }

    @Bean
    public ListUserTasksUseCase listUserTasksUseCase(TaskRepositoryPort repo) {
        return new ListUserTasksUseCase(repo);
    }

    @Bean
    public TaskMapper taskMapper() {
        return new TaskMapper();
    }
}