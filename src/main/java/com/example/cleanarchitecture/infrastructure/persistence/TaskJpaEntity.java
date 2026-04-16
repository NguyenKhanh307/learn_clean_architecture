package com.example.cleanarchitecture.infrastructure.persistence;

import com.example.cleanarchitecture.domain.valueobject.TaskStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA ENTITY - Layer: Infrastructure
 *
 * Đây là class đại diện cho bảng DATABASE — KHÁC với Domain Entity (Task.java).
 *
 * Tại sao phải tách biệt Domain Entity và JPA Entity?
 * → Domain Entity (Task.java) KHÔNG được phép biết về @Table, @Column, @Id...
 * → Nếu đổi từ JPA sang MongoDB hoặc Redis, chỉ cần thay đổi Infrastructure,
 *   Domain và Application layer KHÔNG bị ảnh hưởng.
 *
 * Conventions:
 * - Hậu tố "JpaEntity" để phân biệt với Domain Entity
 * - Class này KHÔNG chứa business logic
 */
@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
public class TaskJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
