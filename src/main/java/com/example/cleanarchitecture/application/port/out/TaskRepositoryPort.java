package com.example.cleanarchitecture.application.port.out;

import com.example.cleanarchitecture.domain.entity.Task;

import java.util.List;
import java.util.Optional;

/**
 * OUTPUT PORT - Layer: Application
 *
 * Đây là điểm quan trọng nhất trong Clean Architecture!
 *
 * Application layer CẦN lưu/đọc dữ liệu, nhưng nó KHÔNG ĐƯỢC biết
 * database là gì (H2, MySQL, MongoDB...).
 *
 * Giải pháp: Định nghĩa Interface "TaskRepositoryPort" tại Application layer.
 * Infrastructure layer sẽ IMPLEMENT interface này.
 *
 * → Dependency bị đảo ngược (Dependency Inversion Principle - DIP)!
 *   Application layer KHÔNG phụ thuộc Infrastructure.
 *   Infrastructure phụ thuộc Application (implement interface của nó).
 */
public interface TaskRepositoryPort {
    Task save(Task task);
    Optional<Task> findById(Long id);
    List<Task> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}
