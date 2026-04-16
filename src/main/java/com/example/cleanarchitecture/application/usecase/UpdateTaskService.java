package com.example.cleanarchitecture.application.usecase;

import com.example.cleanarchitecture.application.dto.UpdateTaskCommand;
import com.example.cleanarchitecture.application.port.in.UpdateTaskUseCase;
import com.example.cleanarchitecture.application.port.out.TaskRepositoryPort;
import com.example.cleanarchitecture.domain.entity.Task;
import com.example.cleanarchitecture.domain.exception.TaskNotFoundException;
import com.example.cleanarchitecture.domain.valueobject.TaskStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * USE CASE IMPLEMENTATION - Layer: Application
 *
 * Xử lý logic cập nhật Task.
 *
 * DATA FLOW khi cập nhật Task:
 *   [1] Controller gọi updateTask(id, command)
 *   [2] Service lấy Domain Entity từ repository (hoặc throw exception nếu không có)
 *   [3] Service gọi Business Method trên Domain Entity
 *       → Entity tự bảo vệ business rules (vd: không cho chuyển TODO → DONE)
 *   [4] Service lưu Entity đã cập nhật qua repository
 *   [5] Trả về Domain Entity đã được cập nhật
 */
@Service
@Transactional
public class UpdateTaskService implements UpdateTaskUseCase {

    private final TaskRepositoryPort taskRepositoryPort;

    public UpdateTaskService(TaskRepositoryPort taskRepositoryPort) {
        this.taskRepositoryPort = taskRepositoryPort;
    }

    @Override
    public Task updateTask(Long taskId, UpdateTaskCommand command) {
        // Bước 1: Lấy Domain Entity — throw exception nếu không tồn tại
        Task task = taskRepositoryPort.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));

        // Bước 2: Cập nhật thông tin cơ bản qua Domain Method
        task.updateDetails(command.title(), command.description());

        // Bước 3: Xử lý thay đổi trạng thái qua Business Logic của Entity
        if (command.status() != null) {
            if (command.status() == TaskStatus.IN_PROGRESS) {
                task.startProgress(); // Domain Entity kiểm tra rule: chỉ từ TODO
            } else if (command.status() == TaskStatus.DONE) {
                task.complete(); // Domain Entity kiểm tra rule: chỉ từ IN_PROGRESS
            }
        }

        // Bước 4: Lưu lại
        return taskRepositoryPort.save(task);
    }
}
