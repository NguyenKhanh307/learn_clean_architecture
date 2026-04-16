package com.example.cleanarchitecture.interfaces.rest;

import com.example.cleanarchitecture.application.dto.CreateTaskCommand;
import com.example.cleanarchitecture.application.dto.UpdateTaskCommand;
import com.example.cleanarchitecture.application.port.in.CreateTaskUseCase;
import com.example.cleanarchitecture.application.port.in.DeleteTaskUseCase;
import com.example.cleanarchitecture.application.port.in.GetTaskUseCase;
import com.example.cleanarchitecture.application.port.in.UpdateTaskUseCase;
import com.example.cleanarchitecture.domain.entity.Task;
import com.example.cleanarchitecture.domain.valueobject.TaskStatus;
import com.example.cleanarchitecture.interfaces.rest.request.CreateTaskRequest;
import com.example.cleanarchitecture.interfaces.rest.request.UpdateTaskRequest;
import com.example.cleanarchitecture.interfaces.rest.response.TaskResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST CONTROLLER - Layer: Interfaces (Driving Adapter)
 *
 * Đây là điểm tiếp nhận HTTP Request từ bên ngoài (Postman, Browser, v.v.).
 *
 * Controller KHÔNG chứa bất kỳ business logic nào.
 * Công việc duy nhất của Controller:
 *   1. Nhận HTTP Request → parse thành Request DTO
 *   2. Map Request DTO → Command (Application Input Port)
 *   3. Gọi Use Case Interface (KHÔNG gọi Service trực tiếp)
 *   4. Map Domain Entity → Response DTO
 *   5. Trả về HTTP Response
 *
 * Lưu ý: Controller inject UseCase INTERFACES, không inject Service implementations.
 * Spring sẽ tự inject đúng implementation thông qua @Service annotation.
 *
 * FULL DATA FLOW ví dụ POST /api/tasks:
 *   Postman → TaskController.createTask()
 *     → CreateTaskCommand
 *     → CreateTaskUseCase.createTask(command)    [Application Layer]
 *       → new Task(title, description)           [Domain Layer]
 *       → TaskRepositoryPort.save(task)          [Output Port]
 *         → TaskRepositoryAdapter.save()         [Infrastructure]
 *           → mapper.toJpaEntity(task)
 *           → TaskJpaRepository.save(jpaEntity)  [Spring Data JPA → H2 DB]
 *           → mapper.toDomainEntity(savedEntity)
 *       ← Task (with generated id)
 *     ← Task
 *   → TaskResponse.from(task)
 *   ← 201 Created { JSON }
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final GetTaskUseCase getTaskUseCase;
    private final UpdateTaskUseCase updateTaskUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;

    public TaskController(CreateTaskUseCase createTaskUseCase,
                          GetTaskUseCase getTaskUseCase,
                          UpdateTaskUseCase updateTaskUseCase,
                          DeleteTaskUseCase deleteTaskUseCase) {
        this.createTaskUseCase = createTaskUseCase;
        this.getTaskUseCase = getTaskUseCase;
        this.updateTaskUseCase = updateTaskUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
    }

    // =========================================================================
    // POST /api/tasks — Tạo task mới
    // =========================================================================
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {
        // Map: HTTP Request → Application Command
        CreateTaskCommand command = new CreateTaskCommand(request.title(), request.description());

        // Gọi Use Case
        Task task = createTaskUseCase.createTask(command);

        // Map: Domain Entity → HTTP Response
        return ResponseEntity.status(HttpStatus.CREATED).body(TaskResponse.from(task));
    }

    // =========================================================================
    // GET /api/tasks — Lấy tất cả tasks
    // =========================================================================
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> responses = getTaskUseCase.getAllTasks()
                .stream()
                .map(TaskResponse::from)
                .toList();
        return ResponseEntity.ok(responses);
    }

    // =========================================================================
    // GET /api/tasks/{id} — Lấy task theo id
    // =========================================================================
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id) {
        Task task = getTaskUseCase.getTaskById(id);
        return ResponseEntity.ok(TaskResponse.from(task));
    }

    // =========================================================================
    // PUT /api/tasks/{id} — Cập nhật task
    // =========================================================================
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id,
                                                    @RequestBody UpdateTaskRequest request) {
        // Convert String status → Domain enum (xử lý null-safe)
        TaskStatus status = null;
        if (request.status() != null) {
            status = TaskStatus.valueOf(request.status().toUpperCase());
        }

        UpdateTaskCommand command = new UpdateTaskCommand(request.title(), request.description(), status);
        Task task = updateTaskUseCase.updateTask(id, command);
        return ResponseEntity.ok(TaskResponse.from(task));
    }

    // =========================================================================
    // DELETE /api/tasks/{id} — Xóa task
    // =========================================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        deleteTaskUseCase.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
