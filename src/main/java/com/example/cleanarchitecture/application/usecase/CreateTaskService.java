package com.example.cleanarchitecture.application.usecase;

import com.example.cleanarchitecture.application.dto.CreateTaskCommand;
import com.example.cleanarchitecture.application.port.in.CreateTaskUseCase;
import com.example.cleanarchitecture.application.port.out.TaskRepositoryPort;
import com.example.cleanarchitecture.domain.entity.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * USE CASE IMPLEMENTATION - Layer: Application
 *
 * Đây là nơi xử lý logic điều phối (orchestration) của use case "Tạo Task".
 *
 * Chú ý:
 * 1. @Service → Spring sẽ inject class này khi controller cần CreateTaskUseCase.
 * 2. Class này IMPLEMENT CreateTaskUseCase (Input Port).
 * 3. Class này SỬ DỤNG TaskRepositoryPort (Output Port) — không biết gì về H2/MySQL.
 *
 * DATA FLOW khi tạo Task:
 *   [1] Controller gọi createTask(command)
 *   [2] Service tạo Domain Entity: new Task(title, description)
 *   [3] Service gọi repository.save(task) → xuống Infrastructure
 *   [4] Trả về Task đã được lưu (có id)
 */
@Service
@Transactional
public class CreateTaskService implements CreateTaskUseCase {

    private final TaskRepositoryPort taskRepositoryPort;

    // Constructor Injection — best practice, không dùng @Autowired trên field
    public CreateTaskService(TaskRepositoryPort taskRepositoryPort) {
        this.taskRepositoryPort = taskRepositoryPort;
    }

    @Override
    public Task createTask(CreateTaskCommand command) {
        // Bước 1: Khởi tạo Domain Entity với business logic mặc định
        Task task = new Task(command.title(), command.description());

        // Bước 2: Lưu qua Output Port (không quan tâm DB là gì)
        return taskRepositoryPort.save(task);
    }
}
