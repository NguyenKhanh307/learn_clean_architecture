package com.example.cleanarchitecture.interfaces.rest.response;

import com.example.cleanarchitecture.domain.entity.Task;
import com.example.cleanarchitecture.domain.valueobject.TaskStatus;

import java.time.LocalDateTime;

/**
 * HTTP RESPONSE - Layer: Interfaces (REST Adapter)
 *
 * Object trả về cho client qua HTTP (sẽ được serialize thành JSON).
 * Tách biệt với Domain Entity để:
 * 1. Kiểm soát những field nào được expose ra ngoài.
 * 2. Có thể thay đổi format response mà không ảnh hưởng Domain.
 *
 * Có static factory method `from(Task)` để tạo Response từ Domain Entity.
 */
public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    /**
     * Static factory method: chuyển Domain Entity → Response DTO
     * Đây là nơi duy nhất biết cả Domain Entity lẫn Response format.
     */
    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
