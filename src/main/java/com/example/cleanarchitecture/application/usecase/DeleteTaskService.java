package com.example.cleanarchitecture.application.usecase;

import com.example.cleanarchitecture.application.port.in.DeleteTaskUseCase;
import com.example.cleanarchitecture.application.port.out.TaskRepositoryPort;
import com.example.cleanarchitecture.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * USE CASE IMPLEMENTATION - Layer: Application
 * Xử lý logic xóa Task.
 */
@Service
@Transactional
public class DeleteTaskService implements DeleteTaskUseCase {

    private final TaskRepositoryPort taskRepositoryPort;

    public DeleteTaskService(TaskRepositoryPort taskRepositoryPort) {
        this.taskRepositoryPort = taskRepositoryPort;
    }

    @Override
    public void deleteTask(Long taskId) {
        // Kiểm tra tồn tại trước khi xóa → ném Domain Exception nếu không có
        if (!taskRepositoryPort.existsById(taskId)) {
            throw new TaskNotFoundException(taskId);
        }
        taskRepositoryPort.deleteById(taskId);
    }
}
