package com.example.cleanarchitecture.infrastructure.mapper;

import com.example.cleanarchitecture.domain.entity.Task;
import com.example.cleanarchitecture.infrastructure.persistence.TaskJpaEntity;
import org.springframework.stereotype.Component;

/**
 * PERSISTENCE MAPPER - Layer: Infrastructure
 *
 * Chịu trách nhiệm chuyển đổi (map) giữa hai thế giới:
 *   - Domain Entity (Task) — dùng trong Application và Domain layer
 *   - JPA Entity (TaskJpaEntity) — dùng trong Infrastructure layer
 *
 * Đây là "cửa khẩu" dữ liệu khi ra/vào Database.
 *
 * DATA FLOW:
 *   Lưu DB:   Domain Task  → toDomainToJpa()  → TaskJpaEntity → H2/MySQL
 *   Đọc DB:   H2/MySQL     → TaskJpaEntity    → toPersistenceToDomain() → Domain Task
 */
@Component
public class TaskPersistenceMapper {

    /**
     * Chuyển Domain Entity → JPA Entity (trước khi lưu vào DB)
     */
    public TaskJpaEntity toJpaEntity(Task task) {
        TaskJpaEntity jpaEntity = new TaskJpaEntity();
        jpaEntity.setId(task.getId());           // null khi tạo mới → DB sẽ tự generate
        jpaEntity.setTitle(task.getTitle());
        jpaEntity.setDescription(task.getDescription());
        jpaEntity.setStatus(task.getStatus());
        jpaEntity.setCreatedAt(task.getCreatedAt());
        jpaEntity.setUpdatedAt(task.getUpdatedAt());
        return jpaEntity;
    }

    /**
     * Chuyển JPA Entity → Domain Entity (sau khi đọc từ DB)
     */
    public Task toDomainEntity(TaskJpaEntity jpaEntity) {
        return new Task(
                jpaEntity.getId(),
                jpaEntity.getTitle(),
                jpaEntity.getDescription(),
                jpaEntity.getStatus(),
                jpaEntity.getCreatedAt(),
                jpaEntity.getUpdatedAt()
        );
    }
}
