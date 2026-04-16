package com.example.cleanarchitecture.interfaces.rest.request;

import jakarta.validation.constraints.NotBlank;

/**
 * HTTP REQUEST - Layer: Interfaces (REST Adapter)
 *
 * Đây là object nhận dữ liệu từ HTTP Request Body (JSON).
 * Chỉ tồn tại trong tầng Interfaces — Application layer không biết class này.
 *
 * Sau khi nhận, Controller sẽ map sang CreateTaskCommand để gọi Use Case.
 */
public record CreateTaskRequest(
        @NotBlank(message = "Title không được để trống")
        String title,

        String description
) {}
