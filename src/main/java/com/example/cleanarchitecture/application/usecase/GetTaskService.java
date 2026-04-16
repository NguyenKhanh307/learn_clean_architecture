package com.example.cleanarchitecture.application.usecase;

import com.example.cleanarchitecture.application.port.in.GetTaskUseCase;
import com.example.cleanarchitecture.application.port.out.TaskRepositoryPort;
import com.example.cleanarchitecture.domain.entity.Task;
import com.example.cleanarchitecture.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * USE CASE IMPLEMENTATION - Layer: Application
 *
 * Xử lý logic truy vấn Task (Query side).
 * Dùng @Transactional(readOnly = true) để tối ưu hiệu năng cho các read-only queries.
 *
 * DATA FLOW khi lấy Task:
 *   [1] Controller gọi getTaskById(id)
 *   [2] Service gọi repository.findById(id) → xuống Infrastructure → query H2
 *   [3] Nếu không có → ném TaskNotFoundException (Domain Exception)
 *   [4] Nếu có → trả về Domain Entity Task
 */
@Service
@Transactional(readOnly = true)
public class GetTaskService implements GetTaskUseCase {

    private final TaskRepositoryPort taskRepositoryPort;

    public GetTaskService(TaskRepositoryPort taskRepositoryPort) {
        this.taskRepositoryPort = taskRepositoryPort;
    }

    @Override
    public Task getTaskById(Long taskId) {
        return taskRepositoryPort.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepositoryPort.findAll();
    }
}
