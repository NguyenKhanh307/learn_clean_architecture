package com.example.cleanarchitecture.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * SPRING DATA REPOSITORY - Layer: Infrastructure
 *
 * Interface thuần Spring Data JPA — xử lý việc giao tiếp với Database.
 * Đây là implementation THẬT của việc lưu/đọc dữ liệu.
 *
 * Lưu ý: Interface này KHÔNG được Application layer biết đến.
 * Application chỉ biết TaskRepositoryPort (Output Port của mình).
 * Adapter (TaskRepositoryAdapter) sẽ là cầu nối.
 */
@Repository
public interface TaskJpaRepository extends JpaRepository<TaskJpaEntity, Long> {
    // Spring Data JPA tự generate: findById, findAll, save, deleteById, existsById...
}
