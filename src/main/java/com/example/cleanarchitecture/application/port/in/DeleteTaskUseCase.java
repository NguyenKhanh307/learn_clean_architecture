package com.example.cleanarchitecture.application.port.in;

/**
 * INPUT PORT - Layer: Application
 * Định nghĩa use case xóa task.
 */
public interface DeleteTaskUseCase {
    void deleteTask(Long taskId);
}
