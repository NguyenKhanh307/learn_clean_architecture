package com.example.cleanarchitecture.application.port.in;

import com.example.cleanarchitecture.application.dto.UpdateTaskCommand;
import com.example.cleanarchitecture.domain.entity.Task;

/**
 * INPUT PORT - Layer: Application
 * Định nghĩa use case cập nhật task.
 */
public interface UpdateTaskUseCase {
    Task updateTask(Long taskId, UpdateTaskCommand command);
}
