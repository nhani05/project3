# API Specification

Base URL local: `http://localhost:8080/api/v1`

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Quy ước

- REST, JSON, version qua path `/api/v1`.
- Dùng DTO; không trả JPA entity.
- Lỗi trả `{ timestamp, status, error, message, path }` qua `GlobalExceptionHandler`.
- Endpoint ghi yêu cầu JWT + RBAC trước khi lên production.

## Endpoint scaffold

| Method | Endpoint | Mô tả | Module |
|---|---|---|---|
| GET | `/bookings/{bookingId}` | Xem booking | booking |
| POST | `/bookings/{bookingId}/confirm` | Xác nhận booking | booking |
| POST | `/bookings/{bookingId}/check-out` | Check-out, phát `BookingCheckedOutEvent` | booking |

## Endpoint theo backlog

Các nhóm API cần bổ sung:

- Auth: register, login, refresh, OTP, Google.
- Listing: search, detail, host CRUD, availability, blocks.
- Booking: quote, create, cancel, check-in/out.
- Payment: create payment, provider webhook, refund.
- Review: create/list review.
- Storage: presign upload.
- Admin: moderation, users, bookings, payments, audit.

Ghi chú: endpoint `POST /bookings/quote` là endpoint client cần dùng và cần implement trong `booking.controller` / `booking.service`.
