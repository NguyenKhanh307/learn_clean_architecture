# Project: Task Management API - Clean Architecture mẫu

Dự án này được xây dựng để minh họa cách triển khai **Clean Architecture** (Kiến trúc Sạch) của Robert C. Martin (Uncle Bob) trong một ứng dụng Spring Boot. Dự án tập trung vào việc làm rõ cách luân chuyển dữ liệu (Data Flow) và sự phân tách trách nhiệm giữa các tầng.

---

## 1. Sơ đồ Kiến trúc & Luồng dữ liệu

Kiến trúc này tuân thủ nguyên tắc **Dependency Rule**: Sự phụ thuộc chỉ hướng vào bên trong. Tầng trung tâm (Domain) không biết gì về các tầng bên ngoài (Infrastructure, Interfaces).

```mermaid
graph TD
    subgraph "External World"
        Postman[Postman / Client]
    end

    subgraph "Layer 4: Interfaces (Adapters)"
        Controller[TaskController]
        ExceptionHandler[GlobalExceptionHandler]
    end

    subgraph "Layer 2: Application (Use Cases)"
        InputPort[Input Ports / Interfaces]
        UseCase[Use Case Implementations / Services]
        OutputPort[Output Ports / Repository Interfaces]
    end

    subgraph "Layer 1: Domain (Core)"
        Entity[Domain Entities / Task]
        ValueObject[Value Objects / TaskStatus]
    end

    subgraph "Layer 3: Infrastructure"
        Adapter[Repository Adapter]
        JPARepo[Spring Data JPA]
        H2[(H2 Database)]
    end

    Postman --> Controller
    Controller --> InputPort
    InputPort --> UseCase
    UseCase --> Entity
    UseCase --> OutputPort
    OutputPort --> Adapter
    Adapter --> JPARepo
    JPARepo --> H2
```

---

## 2. Ý nghĩa từng thành phần (Layer-by-Layer)

### 1. Tầng Domain (Core)
- **Vị trí:** `src/main/java/com/example/cleanarchitecture/domain/`
- **Ý nghĩa:** Chứa các quy tắc nghiệp vụ cốt lõi (Business Logic). Tầng này **hoàn toàn thuần khiết (Pure Java)**, không phụ thuộc vào bất kỳ Framework nào (kể cả Spring hay JPA).
- **Thành phần:**
    - `Task.java`: Entity mang định danh và các quy tắc như "Chỉ có thể hoàn thành khi đang thực hiện".
    - `TaskStatus.java`: Value Object định nghĩa trạng thái.
    - `TaskNotFoundException.java`: Lỗi nghiệp vụ.

### 2. Tầng Application (Use Cases)
- **Vị trí:** `src/main/java/com/example/cleanarchitecture/application/`
- **Ý nghĩa:** Điều phối luồng dữ liệu đến và đi từ Domain, thực hiện các ca sử dụng cụ thể của ứng dụng.
- **Thành phần:**
    - **Input Ports:** Các interface định nghĩa những gì hệ thống có thể làm (vd: `CreateTaskUseCase`).
    - **Output Ports:** Các interface định nghĩa những gì hệ thống cần (vd: `TaskRepositoryPort`).
    - **Services:** Cài đặt các Use Case, điều phối việc gọi Domain và Repository.

### 3. Tầng Infrastructure (Kỹ thuật)
- **Vị trí:** `src/main/java/com/example/cleanarchitecture/infrastructure/`
- **Ý nghĩa:** Chứa các chi tiết kỹ thuật như Persistence (Database), Email, External APIs.
- **Thành phần:**
    - `TaskJpaEntity.java`: Mapping với bảng cơ sở dữ liệu (có `@Table`, `@Column`).
    - `TaskRepositoryAdapter.java`: Cầu nối thực hiện việc chuyển đổi dữ liệu giữa Domain và Database.

### 4. Tầng Interfaces (Adapters)
- **Vị trí:** `src/main/java/com/example/cleanarchitecture/interfaces/`
- **Ý nghĩa:** Tiếp nhận yêu cầu từ bên ngoài (HTTP) và trả về phản hồi.
- **Thành phần:**
    - `TaskController.java`: Tiếp nhận REST request, map dữ liệu sang Command để gọi Use Case.

---

## 3. Giải thích Flow hoạt động (Ví dụ: Tạo Task)

Quy trình diễn ra khi bạn thực hiện một request `POST /api/tasks`:

1.  **Giai đoạn Tiếp nhận (Interfaces Layer):**
    - Postman gửi JSON -> `TaskController`.
    - Controller kiểm tra validation sơ bộ và tạo một `CreateTaskCommand`.
2.  **Giai đoạn Điều phối (Application Layer):**
    - Controller gọi `createTaskUseCase.createTask(command)`.
    - `CreateTaskService` (implementation) tiếp nhận.
3.  **Giai đoạn Nghiệp vụ (Domain Layer):**
    - Service tạo một đối tượng `Task` (Domain Entity). Tại đây, logic mặc định (như trạng thái khởi tạo là TODO) được thực thi trong constructor của Entity.
4.  **Giai đoạn Lưu trữ (Infrastructure Layer):**
    - Service gọi `TaskRepositoryPort.save(task)`. Lưu ý: Service chỉ biết Interface.
    - `TaskRepositoryAdapter` thực hiện:
        - Sử dụng Mapper để đổi `Task` (Domain) -> `TaskJpaEntity` (JPA).
        - Gọi Spring Data JPA để lưu vào H2 DB.
        - Nhận kết quả từ DB, map ngược lại thành `Task` (Domain) để trả về.
5.  **Giai đoạn Phản hồi:**
    - Kết quả flow ngược lại Service -> Controller.
    - Controller đổi `Task` (Domain) -> `TaskResponse` (JSON) và trả về Postman.

---

## 4. Hướng dẫn Test Data với Postman

Sau khi chạy ứng dụng, bạn có thể thực hiện các API sau:

### 1. Tạo mới Task
- **URL:** `POST http://localhost:8080/api/tasks`
- **Body (JSON):**
```json
{
    "title": "Học Clean Architecture",
    "description": "Hiểu rõ về luồng dữ liệu và sự phân tách các layer"
}
```

### 2. Lấy danh sách Task
- **URL:** `GET http://localhost:8080/api/tasks`

### 3. Cập nhật trạng thái (Kiểm tra Business Logic)
- **URL:** `PUT http://localhost:8080/api/tasks/1`
- **Body:**
```json
{
    "status": "IN_PROGRESS"
}
```
*Lưu ý: Nếu bạn cố tình chuyển từ `TODO` sang `DONE` mà bỏ qua `IN_PROGRESS`, hệ thống sẽ ném lỗi 400 nhờ logic bảo vệ tại Domain Entity.*

### 4. Xóa Task
- **URL:** `DELETE http://localhost:8080/api/tasks/1`

---

## 5. Cách vận hành dự án

Dự án sử dụng Maven Wrapper, bạn không cần cài đặt Maven trước.

1.  **Mở Terminal tại thư mục:** `d:\thuctap\cleanarchitecture`
2.  **Build dự án:**
    ```powershell
    ./mvnw clean install
    ```
3.  **Chạy ứng dụng:**
    ```powershell
    ./mvnw spring-boot:run
    ```
4.  **Truy cập H2 Console (Xem dữ liệu trực tiếp):**
    - URL: `http://localhost:8080/h2-console`
    - JDBC URL: `jdbc:h2:mem:taskdb`
    - User/Pass: `sa` / (trống)

---

## 6. Tại sao lại dùng Clean Architecture?

1.  **Độc lập Framework:** Bạn có thể thay đổi Spring Boot sang framework khác mà không phải viết lại logic nghiệp vụ.
2.  **Độc lập Database:** Có thể đổi từ H2 sang PostgreSQL hay MongoDB bằng cách chỉ thay đổi tầng `Infrastructure`.
3.  **Dễ Testing:** Bạn có thể viết Unit Test cho tầng Domain và Application mà không cần khởi động bất kỳ Database hay Server nào.
4.  **Dễ bảo trì:** Khi nghiệp vụ thay đổi, bạn biết chính xác mình cần sửa ở đâu mà không sợ làm hỏng phần kỹ thuật (Infrastructure).
