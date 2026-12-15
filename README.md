# Homestay & Short-Term Rental Platform

Nền tảng đặt homestay / căn hộ ngắn hạn theo mô hình **direct booking**, xây dựng bằng **Java 17 + Spring Boot**. Repository này chỉ chứa **backend (REST API)**; client (web/mobile) được phát triển riêng và giao tiếp qua `/api/v1`. Dự án bao phủ toàn bộ vòng đời lưu trú: đăng homestay → tìm kiếm → đặt phòng → thanh toán → check-in/check-out → vệ sinh → đánh giá.

> Dự án cá nhân phục vụ mục đích học tập và portfolio.

## Mục lục

- [Giới thiệu](#giới-thiệu)
- [Công nghệ](#công-nghệ)
- [Kiến trúc: MVC Monolith 3 layer](#kiến-trúc-mvc-monolith-3-layer)
- [Cấu trúc thư mục](#cấu-trúc-thư-mục)
- [Nghiệp vụ cốt lõi](#nghiệp-vụ-cốt-lõi)
- [Cách chạy dự án](#cách-chạy-dự-án)
- [Biến môi trường](#biến-môi-trường)
- [Testing](#testing)
- [Triển khai](#triển-khai)
- [Tài liệu liên quan](#tài-liệu-liên-quan)

---

## Giới thiệu

| Vai trò | Chức năng chính |
|---|---|
| **Guest** | Đăng ký/đăng nhập, tìm kiếm & lọc homestay, báo giá, đặt phòng, thanh toán online, hủy/hoàn tiền, check-in/out, đánh giá |
| **Host** | Quản lý listing (ảnh, tiện ích, giá, quy tắc), lịch availability, duyệt booking, doanh thu, giao task vệ sinh/bảo trì |
| **Housekeeper / Technician** | Nhận task vệ sinh theo checklist, upload ảnh, xử lý yêu cầu bảo trì |
| **Support / Admin** | Duyệt listing, quản lý người dùng/booking/thanh toán, cấu hình phí & chính sách, dashboard, audit log |

Backlog chi tiết: [`docs/product-backlog.md`](./docs/product-backlog.md).

## Công nghệ

| Thành phần | Công nghệ |
|---|---|
| Backend | Java 17, Spring Boot 3.x, Spring Web MVC, Spring Security, Spring Data JPA |
| Database | PostgreSQL 15+, Flyway |
| Cache / Lock | Redis 7+ (OTP, giữ chỗ booking, rate limit) |
| Storage | AWS S3 (presigned URL) |
| Auth | JWT (access 15 phút, refresh 7 ngày), RBAC |
| Payment | Stripe hoặc VNPay/MoMo (sandbox) |
| API Docs | Springdoc OpenAPI (Swagger UI) |
| Testing | JUnit 5, Mockito, Testcontainers |
| DevOps | Docker, Docker Compose, GitHub Actions, Nginx, AWS EC2 |

---

## Kiến trúc: MVC Monolith 3 layer

Backend là **một ứng dụng Spring Boot duy nhất (monolith)**, tổ chức theo **MVC** và chia **3 layer** rõ ràng. Request đi một chiều từ trên xuống, layer dưới không biết layer trên.

```text
 Client    ──HTTPS/JWT──► Nginx ──► Spring Boot (monolith)
                                    ┌──────────────────────────────────────────┐
                                    │ 1. Presentation layer  (Controller)      │  ← "C" + "V" (JSON/DTO)
                                    │    nhận request, validate, map DTO       │
                                    ├──────────────────────────────────────────┤
                                    │ 2. Business layer      (Service)         │
                                    │    nghiệp vụ, transaction, phân quyền    │
                                    ├──────────────────────────────────────────┤
                                    │ 3. Data access layer   (Repository)      │  ← "M" (Entity)
                                    │    Spring Data JPA, Redis, S3 client     │
                                    └───────┬───────────────┬──────────┬───────┘
                                       PostgreSQL         Redis      AWS S3
```

| Layer | Package | Trách nhiệm | Quy tắc |
|---|---|---|---|
| Presentation | `controller`, `dto` | Định tuyến REST `/api/v1`, validate (`jakarta.validation`), map request/response | Mỏng, **không** chứa nghiệp vụ, **không** trả JPA entity |
| Business | `service` | Quy tắc nghiệp vụ (tính giá, chính sách hủy, giữ chỗ…), `@Transactional` cho thao tác ghi | Chỉ gọi `repository` và service khác; không dùng `HttpServletRequest` |
| Data access | `repository`, `model` (entity) | Truy vấn DB bằng Spring Data JPA (parameterized), entity ánh xạ bảng | Không chứa nghiệp vụ; schema quản lý bằng Flyway |

Quy ước chung:

- Constructor injection; lỗi xử lý tập trung bằng `@RestControllerAdvice` với response lỗi thống nhất.
- Tiền dùng `BigDecimal`, thời gian dùng `Instant`/UTC, trạng thái dùng `enum`.
- Code theo feature (package-by-feature); mỗi feature có đủ 3 layer. Code dùng chung nằm ở `common/`, và `common` không import feature nào.
- Giao tiếp giữa các feature đi qua `service` của feature đó (không truy cập `repository` của feature khác); side-effect chéo (ví dụ booking hoàn tất → tạo task vệ sinh) dùng domain event của Spring.

## Cấu trúc thư mục

```text
rental-property-management-system/
├── backend/
│   ├── src/main/java/com/example/homestay/
│   │   ├── common/               # config, exception, security, util
│   │   ├── user/                 # mỗi feature đều có 3 layer:
│   │   │   ├── controller/       #   Presentation
│   │   │   ├── dto/
│   │   │   ├── service/          #   Business
│   │   │   ├── repository/       #   Data access
│   │   │   └── model/            #   Entity / enum
│   │   ├── listing/
│   │   ├── availability/
│   │   ├── booking/
│   │   ├── payment/
│   │   ├── review/
│   │   ├── housekeeping/
│   │   ├── maintenance/
│   │   ├── notification/
│   │   ├── storage/              # tích hợp S3
│   │   └── admin/
│   ├── src/main/resources/
│   │   ├── application.yml, application-dev.yml, application-prod.yml
│   │   └── db/migration/         # Flyway
│   ├── src/test/
│   ├── Dockerfile
│   └── pom.xml
├── deploy/                       # nginx, systemd, scripts
├── docs/                         # architecture, erd, api-spec, backlog
├── docker-compose.yml
├── .env.example
└── README.md
```

---

## Nghiệp vụ cốt lõi

**Booking lifecycle**

```text
PENDING_PAYMENT → CONFIRMED → CHECKED_IN → COMPLETED
       │              │
       ▼              ▼
    EXPIRED       CANCELLED
```

- **Chống double-booking:** mỗi booking tạo bản ghi theo từng đêm; unique constraint `(listing_id, stay_date)`; ghi trong transaction.
- **Giữ chỗ:** booking `PENDING_PAYMENT` hết hạn sau 15 phút → `EXPIRED`, giải phóng lịch.
- **Tính giá:** Σ giá từng đêm (weekday/weekend) + phí vệ sinh + phụ phí khách/pet + phí nền tảng − giảm giá.
- **Chính sách hủy:** Flexible / Moderate / Strict, hoàn tiền theo mốc thời gian trước check-in.
- **Thanh toán:** webhook xác thực chữ ký và xử lý idempotent; không tin số tiền/trạng thái từ client.
- **Housekeeping:** booking `COMPLETED` → tự tạo task vệ sinh.

---

## Cách chạy dự án

### Yêu cầu

- Java 17+ (dùng `./mvnw`, không cần cài Maven riêng)
- Docker và Docker Compose

### Cách 1 — Chạy dev (backend chạy trực tiếp)

```bash
# 1. Tạo file môi trường
cp .env.example .env

# 2. Chạy PostgreSQL và Redis
docker compose up -d postgres redis

# 3. Backend  →  http://localhost:8080
cd backend
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Flyway tự chạy migration khi backend khởi động.

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Health check: http://localhost:8080/actuator/health

### Cách 2 — Chạy toàn bộ bằng Docker Compose

```bash
cp .env.example .env
docker compose up --build
```

| Service | URL |
|---|---|
| Backend API | http://localhost:8080/api/v1 |
| PostgreSQL | localhost:5432 |
| Redis | localhost:6379 |

Dừng: `docker compose down` (thêm `-v` để xóa dữ liệu DB).

### Build

```bash
cd backend && ./mvnw clean package      # tạo JAR trong backend/target/
```

---

## Biến môi trường

Sao chép từ [`.env.example`](./.env.example) và chỉnh giá trị. **Không commit `.env`** hoặc secret.

| Nhóm | Biến chính |
|---|---|
| App | `SPRING_PROFILES_ACTIVE`, `SERVER_PORT`, `APP_BASE_URL`, `FRONTEND_URL` (origin client được phép gọi API — CORS) |
| Database | `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USERNAME`, `DB_PASSWORD` |
| Redis | `REDIS_HOST`, `REDIS_PORT` |
| JWT | `JWT_SECRET`, `JWT_ACCESS_EXPIRATION_MINUTES`, `JWT_REFRESH_EXPIRATION_DAYS` |
| AWS S3 | `AWS_REGION`, `AWS_S3_BUCKET`, `AWS_S3_PRESIGN_EXPIRATION_MINUTES` (trên EC2 dùng IAM Role, không đặt access key) |
| Payment | `PAYMENT_PROVIDER`, `STRIPE_SECRET_KEY`, `STRIPE_WEBHOOK_SECRET` |
| Mail | `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD` |

---

## Testing

```bash
cd backend && ./mvnw test    # JUnit 5 + Mockito + Testcontainers
```

Ưu tiên: tính giá & chính sách hủy, availability/double-booking (concurrency), payment webhook idempotency, RBAC (guest/host/admin), tự tạo task vệ sinh sau checkout.

---

## Triển khai

- **Backend (EC2):** `./mvnw clean package -DskipTests` → upload JAR → systemd service `homestay-api` → Nginx reverse proxy + HTTPS (certbot). Kiểm tra `GET /actuator/health` sau mỗi lần deploy.
- **Database:** PostgreSQL (Docker hoặc RDS), Redis (Docker hoặc ElastiCache); không mở cổng 5432/6379 ra internet.
- **S3:** bucket private, upload qua presigned URL ngắn hạn, gắn IAM Role cho EC2.

Chi tiết và file mẫu: `deploy/nginx/`, `deploy/systemd/`, `deploy/scripts/deploy.sh`.

---

## Tài liệu liên quan

- [Product Backlog](./docs/product-backlog.md)
- [Architecture](./docs/architecture.md)
- [ERD](./docs/erd.md)
- [API Specification](./docs/api-spec.md)

## License

MIT License — dùng cho mục đích học tập và portfolio.
