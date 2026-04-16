package com.example.cleanarchitecture.application.port.in;

import com.example.cleanarchitecture.domain.entity.Task;

import java.util.List;

/**
 * INPUT PORT - Layer: Application
 *
 * Định nghĩa các query (truy vấn) liên quan đến Task:
 * - Lấy một task theo id
 * - Lấy tất cả tasks
 */
public interface GetTaskUseCase {
    Task getTaskById(Long taskId);
    List<Task> getAllTasks();
}
