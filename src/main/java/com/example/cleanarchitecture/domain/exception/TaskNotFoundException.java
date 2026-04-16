package com.example.cleanarchitecture.domain.exception;

/**
 * DOMAIN EXCEPTION - Layer: Domain
 *
 * Exception thuộc Domain layer, được ném ra khi không tìm thấy Task.
 * Việc định nghĩa exception tại Domain đảm bảo rằng các layer bên ngoài
 * (Application, Infrastructure) sẽ hiểu lỗi này theo ngôn ngữ nghiệp vụ.
 */
public class TaskNotFoundException extends RuntimeException {

    private final Long taskId;

    public TaskNotFoundException(Long taskId) {
        super("Không tìm thấy Task với id: " + taskId);
        this.taskId = taskId;
    }

    public Long getTaskId() {
        return taskId;
    }
}
