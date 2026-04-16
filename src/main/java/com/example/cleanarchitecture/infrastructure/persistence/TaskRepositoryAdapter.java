package com.example.cleanarchitecture.infrastructure.persistence;

import com.example.cleanarchitecture.application.port.out.TaskRepositoryPort;
import com.example.cleanarchitecture.domain.entity.Task;
import com.example.cleanarchitecture.infrastructure.mapper.TaskPersistenceMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * REPOSITORY ADAPTER - Layer: Infrastructure
 *
 * Đây là class QUAN TRỌNG NHẤT trong Infrastructure layer!
 *
 * Pattern: Adapter (hay còn gọi là "Driven Adapter" trong Hexagonal Arch.)
 *
 * Nhiệm vụ:
 *   - IMPLEMENTS TaskRepositoryPort (Output Port của Application layer)
 *   - Sử dụng TaskJpaRepository (Spring Data) để thực sự làm việc với DB
 *   - Sử dụng TaskPersistenceMapper để chuyển đổi giữa 2 loại Entity
 *
 * Tại sao cần Adapter này?
 *   Application layer định nghĩa TaskRepositoryPort với ngôn ngữ Domain:
 *     → save(Task), findById(Long), findAll(), ...
 *   Spring Data JPA hoạt động với JPA Entity (TaskJpaEntity).
 *   Adapter là cầu nối dịch thuật giữa hai thế giới đó.
 *
 * Dependency flow:
 *   Application (TaskRepositoryPort) ← Infrastructure (TaskRepositoryAdapter)
 *   Application KHÔNG phụ thuộc Infrastructure. Đây là Dependency Inversion!
 */
@Component
public class TaskRepositoryAdapter implements TaskRepositoryPort {

    private final TaskJpaRepository jpaRepository;
    private final TaskPersistenceMapper mapper;

    public TaskRepositoryAdapter(TaskJpaRepository jpaRepository,
                                  TaskPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Task save(Task task) {
        // Domain Entity → JPA Entity → lưu DB → JPA Entity có id → Domain Entity
        TaskJpaEntity jpaEntity = mapper.toJpaEntity(task);
        TaskJpaEntity savedEntity = jpaRepository.save(jpaEntity);
        return mapper.toDomainEntity(savedEntity);
    }

    @Override
    public Optional<Task> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomainEntity); // JPA Entity → Domain Entity
    }

    @Override
    public List<Task> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomainEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}
