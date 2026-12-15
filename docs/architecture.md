# Architecture — MVC Monolith, 3 Layer

## Mục tiêu

Backend là **một ứng dụng Spring Boot duy nhất** (một JAR, một PostgreSQL), tổ chức theo **MVC** và chia **3 layer**. Mã nguồn đóng gói theo **feature** (package-by-feature); trong mỗi feature có đủ 3 layer.

```text
Client ─► Controller (Presentation) ─► Service (Business) ─► Repository (Data access) ─► PostgreSQL / Redis / S3
              dto in/out                 @Transactional            JPA entity (model)
```

| Layer | Package | Trách nhiệm | Quy tắc |
|---|---|---|---|
| Presentation | `controller`, `dto` | REST `/api/v1`, validate `jakarta.validation`, map request/response | Mỏng; không chứa nghiệp vụ; không trả JPA entity |
| Business | `service` | Nghiệp vụ (tính giá, chính sách hủy, giữ chỗ...), `@Transactional` cho thao tác ghi | Chỉ gọi `repository` của chính feature và `service` của feature khác; không dùng `HttpServletRequest` |
| Data access | `repository`, `model` | Spring Data JPA (parameterized), entity/enum | Không chứa nghiệp vụ; schema qua Flyway |

Phụ thuộc chỉ đi một chiều: `controller → service → repository`. Layer dưới không biết layer trên.

## Cấu trúc backend

```text
backend/src/main/java/com/example/homestay/
├── HomestayApplication.java
├── common/                  # config, exception (@RestControllerAdvice), security, util
├── user/                    # account, profile, host verification, RBAC
├── listing/                 # homestay, photos, amenities, rules, pricing config
├── availability/            # calendar, blocked dates
├── booking/                 # booking, hold, pricing, cancel, check-in/out
│   ├── controller/          # BookingController
│   ├── dto/                 # BookingRequest, BookingResponse, QuoteResponse
│   ├── service/             # BookingService, PricingCalculator
│   ├── repository/          # BookingRepository, BookingNightRepository
│   ├── model/               # Booking, BookingNight, BookingStatus
│   └── event/               # BookingCheckedOutEvent (Spring ApplicationEvent)
├── payment/                 # payment, webhook idempotency, refunds, payout
├── housekeeping/            # cleaning tasks after check-out
├── maintenance/             # maintenance requests
├── review/                  # two-way reviews
├── notification/            # email, in-app notification, chat
├── storage/                 # S3 presigned URLs
└── admin/                   # moderation, platform admin, audit log
```

Mỗi feature đều có `controller/ dto/ service/ repository/ model/`.

## Quy ước giao tiếp giữa các feature

1. **Đồng bộ qua `service`:** feature A cần dữ liệu của B thì gọi `BService` và nhận DTO/giá trị đơn giản. Không gọi `BRepository`, không thao tác entity của B.
2. **Hệ quả dùng Spring event:** ví dụ khi check-out, `BookingService` publish `BookingCheckedOutEvent` qua `ApplicationEventPublisher`; `housekeeping`, `notification`, `payment` lắng nghe bằng `@TransactionalEventListener`. `booking` không phụ thuộc các feature kia.
3. **`common` không import feature nào.** Code dùng chung (exception, security, config, util) đặt ở `common/`.
4. **Dữ liệu:** một schema PostgreSQL; foreign key giữa bảng cho phép, nhưng truy vấn dữ liệu của feature khác nên đi qua service của feature đó. Chống double-booking bằng unique `(listing_id, stay_date)`.
5. Flyway migration ở `backend/src/main/resources/db/migration`; không sửa migration đã chạy.

Để tránh phụ thuộc vòng, cân nhắc thêm ArchUnit test kiểm tra: `controller` không gọi `repository`, `service` không import `controller`, `common` không import feature.

## Client

Repository này chỉ chứa backend. Client (web/mobile) được phát triển ở repository riêng và chỉ giao tiếp với backend qua REST API `/api/v1` (xác thực bằng JWT). Hợp đồng API được mô tả trong [`api-spec.md`](./api-spec.md) và Swagger UI (`/swagger-ui/index.html`); origin của client được cấu hình qua `FRONTEND_URL` (CORS).
