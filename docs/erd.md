# ERD — Homestay Platform

Tài liệu mô tả mô hình dữ liệu. Backend là MVC monolith 3 layer dùng **một schema PostgreSQL** (`public`), quản lý bằng Flyway.

## Quy ước

- Một database, một schema; bảng đặt tên `snake_case`, số nhiều.
- Cho phép foreign key giữa các bảng của các feature khác nhau khi cần toàn vẹn dữ liệu.
- Entity (`<feature>/model`) chỉ được truy cập qua `repository` của chính feature; feature khác lấy dữ liệu qua `service` (xem `docs/architecture.md`).
- Tiền: `numeric(12,2)`; thời gian: `timestamptz` (UTC).

## Bảng theo feature

| Feature | Bảng chính |
|---|---|
| user | users, roles, user_roles |
| listing | listings, listing_images, amenities |
| availability | availability_days, blocked_dates |
| booking | bookings, booking_nights, booking_holds |
| payment | payments, refunds, payouts |
| review | reviews |
| housekeeping | housekeeping_tasks, task_checklist_items |
| maintenance | maintenance_requests |
| notification | notifications |
| storage | media_objects |

## Booking (thiết kế)

```text
bookings
├── id              bigint PK
├── listing_id      bigint FK -> listings(id)
├── guest_id        bigint FK -> users(id)
├── status          varchar(32)
├── check_in_date   date
├── check_out_date  date
├── total_amount    numeric(12,2)
└── audit columns

booking_nights
├── id              bigint PK
├── booking_id      bigint FK -> bookings(id)
├── listing_id      bigint FK -> listings(id)
├── stay_date       date
└── UNIQUE (listing_id, stay_date)   # chống double-booking
```

> Các bảng còn lại bổ sung theo từng feature. Khi đổi schema, thêm migration Flyway mới trong `backend/src/main/resources/db/migration`; không sửa migration đã chạy.
