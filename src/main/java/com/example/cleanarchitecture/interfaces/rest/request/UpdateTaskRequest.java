package com.example.cleanarchitecture.interfaces.rest.request;

/**
 * HTTP REQUEST - Layer: Interfaces (REST Adapter)
 *
 * Dùng String cho status thay vì enum để nhận giá trị linh hoạt từ JSON.
 * Controller sẽ convert String → TaskStatus trước khi tạo Command.
 *
 * Các giá trị hợp lệ cho status: "TODO", "IN_PROGRESS", "DONE"
 */
public record UpdateTaskRequest(
        String title,
        String description,
        String status
) {}
