package com.example.cleanarchitecture.application.dto;

import com.example.cleanarchitecture.domain.valueobject.TaskStatus;

/**
 * COMMAND - Layer: Application
 *
 * Chứa dữ liệu cần thiết để cập nhật một Task.
 * Dùng Java Record (immutable by default) — phù hợp với Command pattern.
 *
 * `status` ở đây là TaskStatus (Domain type), không phải String.
 * Controller sẽ chuyển đổi từ String → TaskStatus trước khi tạo Command.
 */
public record UpdateTaskCommand(
        String title,
        String description,
        TaskStatus status
) {}
