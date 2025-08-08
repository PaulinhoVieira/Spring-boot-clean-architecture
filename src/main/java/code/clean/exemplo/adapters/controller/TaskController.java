package code.clean.exemplo.adapters.controller;

import code.clean.exemplo.application.dto.TaskRequestDTO;
import code.clean.exemplo.application.dto.TaskResponseDTO;
import code.clean.exemplo.application.usecase.CreateTaskUseCase;
import code.clean.exemplo.application.usecase.ListUserTasksUseCase;
import code.clean.exemplo.domain.model.Task;
import code.clean.exemplo.domain.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final ListUserTasksUseCase listUserTasksUseCase;

    public TaskController(CreateTaskUseCase createTaskUseCase, ListUserTasksUseCase listUserTasksUseCase) {
        this.createTaskUseCase = createTaskUseCase;
        this.listUserTasksUseCase = listUserTasksUseCase;
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody TaskRequestDTO request) {
        // usando um usuário simulado apenas para simulação (sem rotas para user)
        User user = new User(request.userId(), "Mocked User", true); // Simulação de usuário ativo
        Task task = createTaskUseCase.createTask(request, user);
        return ResponseEntity.ok(task);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskResponseDTO>> list(@PathVariable Long userId) {
        return ResponseEntity.ok(listUserTasksUseCase.listTasks(userId));
    }
}
