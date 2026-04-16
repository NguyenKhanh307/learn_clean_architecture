package com.example.cleanarchitecture.application.dto;

/**
 * COMMAND - Layer: Application
 *
 * Command là object mang dữ liệu đầu vào cho một Use Case.
 * Tách biệt với Request (HTTP) để Application layer không biết gì về HTTP.
 *
 * Data Flow:
 *   HTTP Request (JSON)
 *     → Controller nhận CreateTaskRequest
 *     → Controller map sang CreateTaskCommand
 *     → Gọi CreateTaskUseCase.createTask(command)
 *
 * Tại sao cần Command riêng?
 * → Nếu sau này đổi từ REST sang gRPC hoặc Message Queue,
 *   Application layer KHÔNG cần thay đổi gì cả.
 */
public record CreateTaskCommand(
        String title,
        String description
) {}
