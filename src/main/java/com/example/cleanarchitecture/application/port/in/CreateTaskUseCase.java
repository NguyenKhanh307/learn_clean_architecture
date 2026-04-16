package com.example.cleanarchitecture.application.port.in;

import com.example.cleanarchitecture.application.dto.CreateTaskCommand;
import com.example.cleanarchitecture.domain.entity.Task;

/**
 * INPUT PORT - Layer: Application
 *
 * "Port" là khái niệm đặc trưng của Hexagonal (Ports & Adapters) Architecture,
 * được tích hợp vào Clean Architecture.
 *
 * Input Port = Interface định nghĩa "những gì bên ngoài CÓ THỂ yêu cầu ứng dụng làm".
 * Controller sẽ gọi qua Interface này → không bao giờ gọi thẳng vào Service.
 *
 * Lợi ích: Controller không biết gì về Service implementation → loose coupling.
 */
public interface CreateTaskUseCase {
    Task createTask(CreateTaskCommand command);
}
