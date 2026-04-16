package com.example.cleanarchitecture.domain.entity;

import com.example.cleanarchitecture.domain.valueobject.TaskStatus;

import java.time.LocalDateTime;

/**
 * ENTITY - Layer: Domain
 *
 * Đây là Domain Entity - trái tim của Clean Architecture.
 * Quy tắc: Class này là POJO thuần túy, KHÔNG import bất cứ thứ gì từ Spring hay JPA.
 * Nó chỉ chứa business logic (nghiệp vụ) và dữ liệu của Task.
 *
 * Tại sao không dùng Lombok ở đây?
 * → Để bạn thấy rõ Domain Entity là POJO thuần, không phụ thuộc bất kỳ framework nào.
 */
public class Task {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor đầy đủ dùng khi tạo mới (id chưa có)
    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.status = TaskStatus.TODO; // Default status khi tạo mới
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Constructor đầy đủ dùng khi khôi phục từ database
    public Task(Long id, String title, String description, TaskStatus status,
                LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // =====================================================================
    // Business Logic Methods (Đây là phần quan trọng nhất của một Entity!)
    // =====================================================================

    /**
     * Business rule: Chỉ có thể chuyển sang IN_PROGRESS từ trạng thái TODO
     */
    public void startProgress() {
        if (this.status != TaskStatus.TODO) {
            throw new IllegalStateException(
                "Task chỉ có thể bắt đầu khi ở trạng thái TODO. Trạng thái hiện tại: " + this.status
            );
        }
        this.status = TaskStatus.IN_PROGRESS;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Business rule: Chỉ có thể DONE từ trạng thái IN_PROGRESS
     */
    public void complete() {
        if (this.status != TaskStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                "Task chỉ có thể hoàn thành khi đang IN_PROGRESS. Trạng thái hiện tại: " + this.status
            );
        }
        this.status = TaskStatus.DONE;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Cập nhật thông tin cơ bản của task
     */
    public void updateDetails(String title, String description) {
        if (title != null && !title.isBlank()) {
            this.title = title;
        }
        if (description != null) {
            this.description = description;
        }
        this.updatedAt = LocalDateTime.now();
    }

    // =====================================================================
    // Getters (Domain Entity thuần: không có setter để bảo vệ invariants)
    // =====================================================================

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setId(Long id) { this.id = id; }
}
