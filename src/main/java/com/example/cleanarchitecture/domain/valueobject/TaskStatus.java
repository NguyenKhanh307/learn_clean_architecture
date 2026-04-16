package com.example.cleanarchitecture.domain.valueobject;

/**
 * VALUE OBJECT - Layer: Domain
 *
 * Đây là một Value Object trong DDD.
 * Không có identity riêng, chỉ mang ý nghĩa qua giá trị của nó.
 * Dùng enum để thể hiện các trạng thái hợp lệ của một Task.
 */
public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE
}
