# Product Backlog — Homestay & Short-Term Rental Platform

## 1. Thông tin dự án

- **Tên dự án:** Homestay & Short-Term Rental Platform
- **Mục tiêu sản phẩm:** Giúp khách tìm, đặt và trải nghiệm homestay/căn hộ ngắn hạn một cách thuận tiện; giúp chủ nhà quản lý listing, booking, thanh toán và vận hành hiệu quả.
- **Loại hình:** Homestay, căn hộ dịch vụ, căn hộ cho thuê ngắn hạn.
- **Mô hình kinh doanh:** Direct booking; có thể mở rộng channel manager và OTA sau MVP.
- **Người dùng chính:** Khách thuê, chủ nhà, nhân viên vệ sinh, kỹ thuật viên, CSKH, quản trị viên.
- **Phạm vi MVP:** Đăng homestay, tìm kiếm, đặt phòng theo đêm, thanh toán, hủy/hoàn tiền cơ bản, check-in/check-out, vệ sinh, đánh giá và dashboard chủ nhà.
- **Ngoài phạm vi MVP:** Channel manager, dynamic pricing AI, smart lock, tour 360°, đa tiền tệ, affiliate, mobile app native.

## 2. Product Goal

Xây dựng một nền tảng direct booking cho homestay/căn hộ ngắn hạn, nơi khách có thể tìm và đặt phòng an toàn trong vài phút, trong khi chủ nhà có thể quản lý listing, lịch trống, booking, doanh thu và vận hành phòng ở trên cùng một hệ thống.

## 3. Định nghĩa vai trò

| Vai trò | Mô tả |
|---|---|
| Guest | Người tìm kiếm, đặt phòng, thanh toán, lưu trú và đánh giá |
| Host | Người đăng homestay, quản lý giá, lịch, booking, doanh thu và vận hành |
| Housekeeper | Nhân viên vệ sinh thực hiện task dọn phòng |
| Technician | Kỹ thuật viên xử lý yêu cầu bảo trì/sửa chữa |
| Support | CSKH hỗ trợ khách và chủ nhà, xử lý khiếu nại |
| Admin | Quản trị nền tảng, kiểm duyệt listing, cấu hình hệ thống |

## 4. Quy ước ưu tiên

- **P0 – Must have:** Bắt buộc cho MVP, ảnh hưởng trực tiếp đến luồng đặt phòng và doanh thu.
- **P1 – Should have:** Quan trọng cho trải nghiệm và vận hành, nên có trong MVP nếu nguồn lực cho phép.
- **P2 – Could have:** Nâng cao trải nghiệm, có thể làm sau MVP.
- **P3 – Won’t have now:** Không làm trong giai đoạn đầu.

## 5. Definition of Ready

Một backlog item được coi là “Ready” khi:

- Có user story rõ ràng: ai, muốn gì, vì sao.
- Có mô tả nghiệp vụ và business rules.
- Có Acceptance Criteria kiểm thử được.
- Có ước lượng effort.
- Có ưu tiên và thứ tự thực hiện.
- Đã xác định phụ thuộc và rủi ro.
- Có thiết kế UI/UX hoặc đã thống nhất không cần thiết kế.
- Có thể demo hoặc kiểm thử sau khi hoàn thành.

## 6. Definition of Done

Một backlog item được coi là “Done” khi:

- Đã phát triển theo acceptance criteria.
- Đã có unit test hoặc test case cơ bản.
- Đã kiểm thử trên môi trường staging/dev.
- Đã review code.
- Đã xử lý các lỗi nghiêm trọng.
- Đã cập nhật tài liệu API/database nếu cần.
- Đã được Product Owner hoặc stakeholder chấp nhận.

# 7. Epic 1 — Tài khoản và vai trò

## HB-001: Đăng ký tài khoản

- **User story:** Là khách hoặc chủ nhà, tôi muốn đăng ký tài khoản bằng email hoặc số điện thoại để sử dụng nền tảng.
- **Mô tả:** Hệ thống cho phép đăng ký bằng email/số điện thoại, gửi OTP xác thực và tạo hồ sơ cơ bản.
- **Acceptance criteria:**
  - Người dùng có thể đăng ký bằng email hoặc số điện thoại.
  - Hệ thống gửi OTP và xác thực trong thời hạn quy định.
  - Email/số điện thoại trùng không thể đăng ký lại.
  - Mật khẩu phải đáp ứng chính sách bảo mật.
  - Sau đăng ký, người dùng được chuyển đến trang hoàn thiện hồ sơ.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** OTP/SMS/Email service
- **Trạng thái:** Backlog

## HB-002: Đăng nhập và xác thực

- **User story:** Là người dùng, tôi muốn đăng nhập an toàn để truy cập tài khoản và dữ liệu của mình.
- **Mô tả:** Hỗ trợ đăng nhập email/mật khẩu, số điện thoại/OTP, Google. Có chức năng quên mật khẩu và đăng xuất.
- **Acceptance criteria:**
  - Người dùng đăng nhập thành công bằng các phương thức được hỗ trợ.
  - Hệ thống phát hành access token và refresh token.
  - Người dùng có thể đặt lại mật khẩu qua email/OTP.
  - Đăng xuất làm mất hiệu lực session hiện tại.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-001
- **Trạng thái:** Backlog

## HB-003: Hồ sơ người dùng

- **User story:** Là khách hoặc chủ nhà, tôi muốn quản lý hồ sơ cá nhân để các bên có thể nhận diện và liên hệ với tôi.
- **Mô tả:** Hồ sơ gồm tên, ảnh đại diện, số điện thoại, email, giới thiệu, địa chỉ và thông tin xác minh.
- **Acceptance criteria:**
  - Người dùng có thể xem và cập nhật hồ sơ.
  - Ảnh đại diện được upload và hiển thị đúng.
  - Thông tin nhạy cảm không hiển thị công khai nếu người dùng không cho phép.
- **Ưu tiên:** P0
- **Ước lượng:** 3 SP
- **Trạng thái:** Backlog

## HB-004: Xác minh chủ nhà

- **User story:** Là nền tảng, tôi muốn xác minh danh tính chủ nhà để tăng độ tin cậy và giảm rủi ro lừa đảo.
- **Mô tả:** Chủ nhà upload CCCD/hộ chiếu và selfie; hệ thống lưu trạng thái xác minh.
- **Acceptance criteria:**
  - Chủ nhà có thể upload giấy tờ và selfie.
  - Admin có thể duyệt hoặc từ chối với lý do.
  - Listing của chủ nhà chưa xác minh không thể được duyệt công khai.
- **Ưu tiên:** P1
- **Ước lượng:** 5 SP
- **Trạng thái:** Backlog

## HB-005: Phân quyền theo vai trò

- **User story:** Là quản trị viên, tôi muốn phân quyền theo vai trò để mỗi người chỉ truy cập đúng chức năng cần thiết.
- **Mô tả:** Áp dụng RBAC cho guest, host, housekeeper, technician, support, admin.
- **Acceptance criteria:**
  - Mỗi vai trò chỉ truy cập được API và màn hình được phép.
  - Host chỉ quản lý listing/booking thuộc quyền sở hữu của mình.
  - Admin có thể quản lý toàn bộ dữ liệu.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Trạng thái:** Backlog

# 8. Epic 2 — Quản lý homestay

## HB-010: Tạo homestay

- **User story:** Là chủ nhà, tôi muốn tạo homestay để khách có thể tìm và đặt phòng.
- **Mô tả:** Chủ nhà nhập tên, mô tả, địa chỉ, loại hình, số khách, phòng ngủ, giường, phòng vệ sinh, tiện ích và quy tắc nhà.
- **Acceptance criteria:**
  - Chủ nhà có thể tạo listing ở trạng thái “Draft”.
  - Các trường bắt buộc phải được validate.
  - Listing chưa hoàn thiện không thể submit duyệt.
  - Listing được lưu nháp và có thể chỉnh sửa.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-003
- **Trạng thái:** Backlog

## HB-011: Upload ảnh và video

- **User story:** Là chủ nhà, tôi muốn tải ảnh/video để khách hiểu rõ không gian và tiện nghi của homestay.
- **Mô tả:** Hỗ trợ upload nhiều ảnh, sắp xếp ảnh chính/phụ, upload video và thumbnail.
- **Acceptance criteria:**
  - Chủ nhà có thể upload tối thiểu 1 ảnh và tối đa 20 ảnh.
  - Có thể chọn ảnh cover.
  - Ảnh được tối ưu và hiển thị theo thứ tự.
  - Video có thể upload hoặc nhúng link.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-010, File storage
- **Trạng thái:** Backlog

## HB-012: Thiết lập tiện ích và quy tắc nhà

- **User story:** Là chủ nhà, tôi muốn khai báo tiện ích và quy tắc nhà để khách biết trước điều kiện lưu trú.
- **Mô tả:** Tiện ích gồm wifi, điều hòa, bếp, máy giặt, parking, pet-friendly, workspace; quy tắc gồm không hút thuốc, không tiệc, giờ yên tĩnh.
- **Acceptance criteria:**
  - Chủ nhà chọn được tiện ích từ danh mục.
  - Chủ nhà thiết lập quy tắc nhà dạng text/boolean.
  - Tiện ích được dùng làm bộ lọc tìm kiếm.
- **Ưu tiên:** P0
- **Ước lượng:** 3 SP
- **Phụ thuộc:** HB-010
- **Trạng thái:** Backlog

## HB-013: Thiết lập vị trí

- **User story:** Là chủ nhà, tôi muốn thiết lập vị trí homestay để khách có thể tìm theo khu vực và xem bản đồ.
- **Mô tả:** Lưu địa chỉ, thành phố, quận/huyện, tọa độ và hướng dẫn di chuyển.
- **Acceptance criteria:**
  - Chủ nhà nhập địa chỉ hoặc chọn vị trí trên bản đồ.
  - Hệ thống lưu latitude/longitude.
  - Trang chi tiết hiển thị vị trí gần đúng, không lộ địa chỉ chính xác trước khi booking.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-010, Map service
- **Trạng thái:** Backlog

## HB-014: Thiết lập giá và phí

- **User story:** Là chủ nhà, tôi muốn thiết lập giá thuê và các phụ phí để hệ thống tính đúng tổng giá booking.
- **Mô tả:** Giá cơ bản theo đêm, giá cuối tuần, phí vệ sinh, phí khách thêm, phí pet, phí dịch vụ.
- **Acceptance criteria:**
  - Chủ nhà thiết lập giá cơ bản theo đêm.
  - Có thể thiết lập giá khác cho cuối tuần.
  - Có thể thêm phí vệ sinh một lần.
  - Có thể thiết lập phí khách thêm vượt số khách cơ bản.
  - Tổng giá hiển thị rõ ràng trước khi đặt phòng.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-010
- **Trạng thái:** Backlog

## HB-015: Thiết lập chính sách booking

- **User story:** Là chủ nhà, tôi muốn thiết lập chính sách hủy, giờ check-in/check-out và số đêm tối thiểu để kiểm soát booking.
- **Mô tả:** Cấu hình cancellation policy, check-in/check-out time, min/max nights, instant book.
- **Acceptance criteria:**
  - Chủ nhà chọn chính sách hủy: linh hoạt, trung bình, nghiêm ngặt.
  - Chủ nhà thiết lập giờ check-in/check-out.
  - Hệ thống chặn booking không满足 số đêm tối thiểu.
  - Chủ nhà có thể bật/tắt instant book.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-014
- **Trạng thái:** Backlog

## HB-016: Quản lý lịch availability

- **User story:** Là chủ nhà, tôi muốn quản lý lịch trống theo đêm để tránh nhận booking khi phòng không sẵn sàng.
- **Mô tả:** Hiển thị calendar theo tháng, cho phép block ngày và xem các booking hiện có.
- **Acceptance criteria:**
  - Chủ nhà xem được lịch theo tháng.
  - Chủ nhà có thể block ngày vì bảo trì hoặc lý do cá nhân.
  - Ngày đã block không thể đặt.
  - Ngày đã có booking không thể block hoặc chỉnh sửa xung đột.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-010
- **Trạng thái:** Backlog

## HB-017: Quản lý trạng thái listing

- **User story:** Là chủ nhà, tôi muốn quản lý trạng thái listing để kiểm soát homestay hiển thị trên nền tảng.
- **Mô tả:** Trạng thái gồm Draft, Pending review, Active, Paused, Blocked, Inactive.
- **Acceptance criteria:**
  - Chủ nhà có thể submit listing để duyệt.
  - Admin duyệt hoặc từ chối với lý do.
  - Listing Active mới hiển thị công khai.
  - Listing Paused không nhận booking mới nhưng giữ booking hiện có.
- **Ưu tiên:** P0
- **Ước lượng:** 3 SP
- **Phụ thuộc:** HB-010, HB-004
- **Trạng thái:** Backlog

## HB-018: Kiểm duyệt listing

- **User story:** Là admin, tôi muốn kiểm duyệt listing để đảm bảo thông tin, ảnh và giá hợp lệ.
- **Mô tả:** Admin xem listing, ảnh, mô tả, giá, quy tắc và quyết định duyệt/từ chối.
- **Acceptance criteria:**
  - Admin xem được danh sách listing chờ duyệt.
  - Admin có thể duyệt hoặc từ chối với lý do.
  - Chủ nhà nhận thông báo kết quả duyệt.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-017
- **Trạng thái:** Backlog

# 9. Epic 3 — Tìm kiếm và khám phá

## HB-020: Tìm kiếm homestay

- **User story:** Là khách, tôi muốn tìm homestay theo điểm đến, ngày và số khách để chọn nơi phù hợp.
- **Mô tả:** Tìm theo destination, check-in, check-out, số khách; chỉ hiển thị listing Active và có lịch trống.
- **Acceptance criteria:**
  - Khách nhập điểm đến, ngày nhận/trả và số khách.
  - Kết quả chỉ gồm listing Active.
  - Listing không đủ chỗ hoặc không trống lịch bị loại khỏi kết quả.
  - Kết quả hiển thị ảnh, tên, giá/đêm, đánh giá và vị trí.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-010, HB-016
- **Trạng thái:** Backlog

## HB-021: Bộ lọc và sắp xếp

- **User story:** Là khách, tôi muốn lọc và sắp xếp kết quả để nhanh chóng tìm homestay phù hợp.
- **Mô tả:** Lọc theo giá, loại homestay, số phòng ngủ, tiện ích, đánh giá, khu vực; sắp xếp theo giá, đánh giá, mới nhất.
- **Acceptance criteria:**
  - Khách áp dụng được nhiều bộ lọc cùng lúc.
  - Kết quả cập nhật theo bộ lọc.
  - Khách có thể xóa bộ lọc.
  - URL chứa tham số filter để có thể chia sẻ.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-020
- **Trạng thái:** Backlog

## HB-022: Bản đồ tìm kiếm

- **User story:** Là khách, tôi muốn xem homestay trên bản đồ để đánh giá vị trí và khu vực xung quanh.
- **Mô tả:** Hiển thị listing trên map, cluster khi zoom xa, click marker để xem preview.
- **Acceptance criteria:**
  - Khách xem được listing trên bản đồ.
  - Marker hiển thị giá hoặc ảnh thumbnail.
  - Click marker mở preview listing.
  - Di chuyển bản đồ cập nhật kết quả trong vùng nhìn thấy.
- **Ưu tiên:** P1
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-020, Map service
- **Trạng thái:** Backlog

## HB-023: Trang chi tiết homestay

- **User story:** Là khách, tôi muốn xem chi tiết homestay để quyết định có nên đặt phòng hay không.
- **Mô tả:** Trang gồm gallery, mô tả, tiện ích, quy tắc, đánh giá, vị trí, chính sách hủy, bảng giá và form đặt phòng.
- **Acceptance criteria:**
  - Hiển thị gallery ảnh/video.
  - Hiển thị mô tả, tiện ích, quy tắc và chính sách hủy.
  - Hiển thị đánh giá và review.
  - Hiển thị tổng giá theo ngày đã chọn.
  - Hiển thị nút Đặt phòng hoặc Yêu cầu đặt phòng.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-010, HB-014, HB-015
- **Trạng thái:** Backlog

## HB-024: Lưu yêu thích

- **User story:** Là khách, tôi muốn lưu homestay yêu thích để quay lại xem sau.
- **Mô tả:** Khách có thể thêm/xóa listing khỏi wishlist.
- **Acceptance criteria:**
  - Khách đăng nhập có thể thêm/xóa listing khỏi wishlist.
  - Wishlist hiển thị danh sách listing đã lưu.
  - Khách chưa đăng nhập được yêu cầu đăng nhập khi lưu.
- **Ưu tiên:** P1
- **Ước lượng:** 3 SP
- **Phụ thuộc:** HB-023
- **Trạng thái:** Backlog

## HB-025: Gợi ý homestay tương tự

- **User story:** Là khách, tôi muốn xem homestay tương tự để có thêm lựa chọn phù hợp.
- **Mô tả:** Gợi ý theo khu vực, giá, số khách, tiện ích và đánh giá.
- **Acceptance criteria:**
  - Trang chi tiết hiển thị tối thiểu 4 listing tương tự.
  - Listing tương tự không bao gồm listing đang xem.
  - Ưu tiên listing cùng khu vực và cùng mức giá.
- **Ưu tiên:** P1
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-023
- **Trạng thái:** Backlog

# 10. Epic 4 — Đặt phòng và giá

## HB-030: Kiểm tra availability

- **User story:** Là khách, tôi muốn biết homestay còn trống trong khoảng ngày mình chọn để tránh đặt trùng.
- **Mô tả:** Hệ thống kiểm tra availability theo từng đêm dựa trên booking hiện có, block date và trạng thái listing.
- **Acceptance criteria:**
  - Hệ thống kiểm tra từng đêm trong khoảng check-in/check-out.
  - Nếu có bất kỳ đêm nào không trống, không cho phép đặt.
  - Booking đang Pending payment vẫn khóa lịch trong thời gian giữ chỗ.
  - Booking bị hủy sẽ giải phóng lịch.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-016, HB-017
- **Trạng thái:** Backlog

## HB-031: Chống double-book

- **User story:** Là nền tảng, tôi muốn chống double-book để đảm bảo một homestay không bị hai khách đặt trong cùng thời gian.
- **Mô tả:** Sử dụng transaction/lock hoặc optimistic concurrency khi tạo booking.
- **Acceptance criteria:**
  - Hai request đặt cùng khoảng ngày chỉ có một request thành công.
  - Request thất bại nhận thông báo rõ ràng.
  - Booking thành công khóa toàn bộ các đêm liên quan.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-030
- **Trạng thái:** Backlog

## HB-032: Tính giá booking

- **User story:** Là khách, tôi muốn thấy tổng giá minh bạch trước khi đặt phòng.
- **Mô tả:** Tính giá theo đêm, phí vệ sinh, phí khách thêm, phí pet, phí dịch vụ và giảm giá.
- **Acceptance criteria:**
  - Tổng giá = giá đêm x số đêm + phí vệ sinh + phụ phí + phí dịch vụ - giảm giá.
  - Giá hiển thị rõ từng thành phần.
  - Giá không thay đổi sau khi booking được xác nhận.
  - Hệ thống chặn giá âm hoặc booking 0 đêm.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-014, HB-030
- **Trạng thái:** Backlog

## HB-033: Tạo booking

- **User story:** Là khách, tôi muốn đặt homestay để giữ chỗ cho chuyến đi của mình.
- **Mô tả:** Khách chọn ngày, số khách, xem tổng giá và tạo booking.
- **Acceptance criteria:**
  - Khách có thể tạo booking khi availability hợp lệ.
  - Booking lưu guest info, listing, check-in/check-out, số khách, tổng giá.
  - Booking ban đầu ở trạng thái Pending payment hoặc Pending host approval.
  - Hệ thống tạo mã booking duy nhất.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-030, HB-032
- **Trạng thái:** Backlog

## HB-034: Giữ chỗ tạm thời

- **User story:** Là khách, tôi muốn có thời gian để hoàn tất thanh toán mà không bị người khác đặt mất.
- **Mô tả:** Booking Pending payment giữ lịch trong 15 phút; hết thời gian sẽ tự hủy.
- **Acceptance criteria:**
  - Booking Pending payment khóa availability trong 15 phút.
  - Hết 15 phút, booking tự chuyển sang Expired/Cancelled.
  - Khách nhận cảnh báo thời gian còn lại.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-033
- **Trạng thái:** Backlog

## HB-035: Instant book

- **User story:** Là khách, tôi muốn đặt phòng ngay mà không cần chờ chủ nhà duyệt.
- **Mô tả:** Listing bật instant book cho phép booking tự động Confirmed sau thanh toán.
- **Acceptance criteria:**
  - Listing có instant book cho phép booking tự động xác nhận.
  - Listing không bật instant book tạo booking Pending host approval.
  - Chủ nhà có thể chấp nhận hoặc từ chối trong thời hạn quy định.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-033, HB-015
- **Trạng thái:** Backlog

## HB-036: Hủy booking và hoàn tiền

- **User story:** Là khách, tôi muốn hủy booking và nhận hoàn tiền theo chính sách đã công bố.
- **Mô tả:** Hệ thống tính refund theo cancellation policy và thời điểm hủy.
- **Acceptance criteria:**
  - Khách có thể hủy booking từ trang Chuyến đi của tôi.
  - Hệ thống tính refund theo policy: linh hoạt, trung bình, nghiêm ngặt.
  - Booking chuyển sang Cancelled.
  - Availability được giải phóng.
  - Khách và chủ nhà nhận thông báo.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-033, HB-015, Payment gateway
- **Trạng thái:** Backlog

## HB-037: Hủy booking bởi chủ nhà

- **User story:** Là chủ nhà, tôi muốn hủy booking khi có sự cố ngoài kiểm soát, kèm thông báo cho khách.
- **Mô tả:** Chủ nhà hủy booking với lý do; hệ thống hoàn tiền và ghi nhận tỷ lệ hủy.
- **Acceptance criteria:**
  - Chủ nhà chỉ hủy booking thuộc listing của mình.
  - Bắt buộc nhập lý do hủy.
  - Khách nhận thông báo và hoàn tiền theo quy định.
  - Hệ thống ghi nhận host cancellation rate.
- **Ưu tiên:** P1
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-036
- **Trạng thái:** Backlog

## HB-038: Mã giảm giá

- **User story:** Là khách, tôi muốn áp mã giảm giá để nhận ưu đãi khi đặt phòng.
- **Mô tả:** Admin/host tạo voucher theo % hoặc số tiền cố định, giới hạn thời gian và số lần dùng.
- **Acceptance criteria:**
  - Khách áp dụng mã hợp lệ.
  - Hệ thống kiểm tra thời hạn, số lần dùng và điều kiện áp dụng.
  - Giảm giá hiển thị trong breakdown giá.
  - Mã không hợp lệ hiển thị lỗi rõ ràng.
- **Ưu tiên:** P2
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-032
- **Trạng thái:** Backlog

# 11. Epic 5 — Thanh toán và tài chính

## HB-040: Thanh toán booking

- **User story:** Là khách, tôi muốn thanh toán online để hoàn tất đặt phòng.
- **Mô tả:** Tích hợp payment gateway, hỗ trợ thẻ/QR/ví điện tử tùy thị trường.
- **Acceptance criteria:**
  - Khách thấy tổng tiền trước khi thanh toán.
  - Thanh toán thành công chuyển booking sang Confirmed.
  - Thanh toán thất bại giữ booking Pending payment hoặc cho phép thử lại.
  - Hệ thống lưu transaction reference.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-033, Payment gateway
- **Trạng thái:** Backlog

## HB-041: Xử lý callback/webhook thanh toán

- **User story:** Là nền tảng, tôi muốn xử lý webhook thanh toán để cập nhật trạng thái booking chính xác.
- **Mô tả:** Nhận callback từ payment gateway, verify signature, cập nhật payment và booking.
- **Acceptance criteria:**
  - Webhook được verify signature.
  - Thanh toán thành công cập nhật booking Confirmed.
  - Thanh toán thất bại cập nhật Payment Failed.
  - Webhook trùng lặp không tạo payment trùng.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-040
- **Trạng thái:** Backlog

## HB-042: Hóa đơn và lịch sử giao dịch

- **User story:** Là khách, tôi muốn xem hóa đơn và lịch sử giao dịch để đối chiếu chi tiêu.
- **Mô tả:** Hiển thị booking, số tiền, ngày thanh toán, phương thức, trạng thái và hóa đơn PDF.
- **Acceptance criteria:**
  - Khách xem được lịch sử payment.
  - Khách tải được hóa đơn PDF.
  - Chủ nhà xem được payment của booking thuộc listing mình.
- **Ưu tiên:** P1
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-040
- **Trạng thái:** Backlog

## HB-043: Hoàn tiền

- **User story:** Là khách, tôi muốn nhận hoàn tiền khi hủy booking theo chính sách.
- **Mô tả:** Tạo refund request đến payment gateway và cập nhật trạng thái refund.
- **Acceptance criteria:**
  - Hệ thống tính refund amount theo cancellation policy.
  - Refund được gửi đến payment gateway.
  - Trạng thái refund cập nhật khi gateway xác nhận.
  - Khách và chủ nhà nhận thông báo.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-036, HB-040
- **Trạng thái:** Backlog

## HB-044: Payout cho chủ nhà

- **User story:** Là chủ nhà, tôi muốn nhận tiền sau khi khách check-in/check-out theo chính sách nền tảng.
- **Mô tả:** Hệ thống tính net payout = booking amount - platform fee - payment fee - refund.
- **Acceptance criteria:**
  - Hệ thống tạo payout record sau điều kiện release fund.
  - Chủ nhà xem được payout history.
  - Admin có thể duyệt payout thủ công trong giai đoạn đầu.
- **Ưu tiên:** P1
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-040, HB-043
- **Trạng thái:** Backlog

# 12. Epic 6 — Giao tiếp và thông báo

## HB-050: Chat giữa khách và chủ nhà

- **User story:** Là khách, tôi muốn chat với chủ nhà để hỏi thông tin trước khi đặt phòng.
- **Mô tả:** Chat realtime trong context listing/booking, hỗ trợ text và ảnh.
- **Acceptance criteria:**
  - Khách và chủ nhà chat được trong cùng conversation.
  - Tin nhắn hiển thị realtime.
  - Có thể gửi ảnh.
  - Tin nhắn lưu lịch sử theo booking/listing.
- **Ưu tiên:** P1
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-033
- **Trạng thái:** Backlog

## HB-051: Thông báo hệ thống

- **User story:** Là người dùng, tôi muốn nhận thông báo về booking, thanh toán và check-in để không bỏ lỡ thông tin quan trọng.
- **Mô tả:** Gửi in-app notification, email và SMS/Zalo tùy cấu hình.
- **Acceptance criteria:**
  - Booking mới tạo gửi thông báo cho host.
  - Booking confirmed gửi thông báo cho guest và host.
  - Hủy/hoàn tiền gửi thông báo cho các bên liên quan.
  - Người dùng có thể bật/tắt loại thông báo.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-033, HB-040
- **Trạng thái:** Backlog

## HB-052: Tin nhắn tự động

- **User story:** Là chủ nhà, tôi muốn gửi tin nhắn tự động để giảm thao tác lặp lại với khách.
- **Mô tả:** Template cho booking confirmed, nhắc check-in, hướng dẫn, nhắc check-out, cảm ơn và mời đánh giá.
- **Acceptance criteria:**
  - Hệ thống gửi tin nhắn theo trigger booking.
  - Chủ nhà có thể chỉnh template.
  - Tin nhắn hỗ trợ biến như guest name, check-in time, address.
- **Ưu tiên:** P2
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-050, HB-051
- **Trạng thái:** Backlog

## HB-053: Digital welcome book

- **User story:** Là khách, tôi muốn xem hướng dẫn lưu trú để tự phục vụ trong thời gian ở.
- **Mô tả:** Trang gồm wifi, quy tắc, thiết bị, địa điểm gần, số khẩn cấp và hướng dẫn check-in.
- **Acceptance criteria:**
  - Khách truy cập welcome book sau booking confirmed.
  - Nội dung do host cấu hình.
  - Có thể thêm ảnh, link và hướng dẫn.
- **Ưu tiên:** P2
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-010, HB-033
- **Trạng thái:** Backlog

# 13. Epic 7 — Check-in và check-out

## HB-060: Check-in

- **User story:** Là khách, tôi muốn check-in để xác nhận đã đến và bắt đầu kỳ lưu trú.
- **Mô tả:** Khách xác nhận check-in; host có thể xem trạng thái và thời gian.
- **Acceptance criteria:**
  - Khách check-in trong khoảng thời gian cho phép.
  - Hệ thống ghi nhận thời gian check-in.
  - Host nhận thông báo.
  - Booking chuyển sang Checked-in/In-stay.
- **Ưu tiên:** P0
- **Ước lượng:** 3 SP
- **Phụ thuộc:** HB-033
- **Trạng thái:** Backlog

## HB-061: Check-out

- **User story:** Là khách, tôi muốn check-out để kết thúc kỳ lưu trú và kích hoạt quy trình vệ sinh.
- **Mô tả:** Khách xác nhận check-out; hệ thống ghi nhận thời gian và tạo housekeeping task.
- **Acceptance criteria:**
  - Khách check-out sau khi hết kỳ lưu trú hoặc theo chính sách.
  - Hệ thống ghi nhận thời gian check-out.
  - Booking chuyển sang Completed.
  - Tạo housekeeping task cho listing.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-060, HB-070
- **Trạng thái:** Backlog

## HB-062: Biên bản hiện trạng

- **User story:** Là chủ nhà, tôi muốn lưu biên bản hiện trạng trước/sau lưu trú để xử lý thiệt hại nếu có.
- **Mô tả:** Upload ảnh, ghi chú và xác nhận tình trạng phòng.
- **Acceptance criteria:**
  - Host/housekeeper upload ảnh trước/sau.
  - Ghi nhận hư hỏng và mô tả.
  - Lưu lịch sử theo booking.
- **Ưu tiên:** P2
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-060, HB-061
- **Trạng thái:** Backlog

## HB-063: Check-in muộn / check-out trễ

- **User story:** Là khách, tôi muốn yêu cầu check-in sớm hoặc check-out muộn nếu chủ nhà đồng ý.
- **Mô tả:** Guest gửi request, host chấp nhận/từ chối, có thể phát sinh phụ phí.
- **Acceptance criteria:**
  - Guest gửi request với thời gian mong muốn.
  - Host chấp nhận/từ chối.
  - Nếu chấp nhận, hệ thống có thể thêm phụ phí.
  - Thông báo gửi cho cả hai bên.
- **Ưu tiên:** P2
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-060, HB-061
- **Trạng thái:** Backlog

# 14. Epic 8 — Vận hành và vệ sinh

## HB-070: Tạo task vệ sinh tự động

- **User story:** Là chủ nhà, tôi muốn hệ thống tự tạo task vệ sinh sau check-out để phòng sẵn sàng cho khách tiếp theo.
- **Mô tả:** Khi booking Completed, hệ thống tạo housekeeping task cho listing và ngày check-out.
- **Acceptance criteria:**
  - Task được tạo sau check-out.
  - Task gắn với listing, booking và ngày thực hiện.
  - Task có trạng thái Pending/In progress/Completed.
  - Nếu có booking tiếp theo, hiển thị deadline trước check-in.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-061
- **Trạng thái:** Backlog

## HB-071: Checklist vệ sinh

- **User story:** Là nhân viên vệ sinh, tôi muốn có checklist để đảm bảo phòng được dọn đúng chuẩn.
- **Mô tả:** Checklist gồm giường, khăn, nhà vệ sinh, bếp, rác, tiện nghi và kiểm tra hư hỏng.
- **Acceptance criteria:**
  - Housekeeper xem được task được phân công.
  - Housekeeper tick từng mục checklist.
  - Có thể upload ảnh trước/sau.
  - Task chỉ Complete khi các mục bắt buộc hoàn thành.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-070
- **Trạng thái:** Backlog

## HB-072: Phân công nhân viên vệ sinh

- **User story:** Là chủ nhà, tôi muốn phân công housekeeper để đảm bảo task được xử lý đúng người.
- **Mô tả:** Host gán task cho housekeeper và theo dõi tiến độ.
- **Acceptance criteria:**
  - Host gán task cho housekeeper.
  - Housekeeper nhận thông báo.
  - Host xem trạng thái task.
- **Ưu tiên:** P1
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-070
- **Trạng thái:** Backlog

## HB-073: Yêu cầu bảo trì

- **User story:** Là chủ nhà hoặc khách, tôi muốn báo sự cố để được xử lý nhanh chóng.
- **Mô tả:** Tạo maintenance request với mô tả, ảnh, mức ưu tiên và trạng thái.
- **Acceptance criteria:**
  - Có thể tạo request với ảnh và mô tả.
  - Có mức ưu tiên Low/Medium/High/Urgent.
  - Trạng thái: Open, Assigned, In progress, Resolved, Closed.
  - Technician nhận thông báo khi được phân công.
- **Ưu tiên:** P1
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-010
- **Trạng thái:** Backlog

## HB-074: Quản lý work order

- **User story:** Là chủ nhà, tôi muốn quản lý work order bảo trì để theo dõi chi phí và tiến độ sửa chữa.
- **Mô tả:** Tạo work order từ maintenance request, phân công technician, ghi nhận chi phí.
- **Acceptance criteria:**
  - Host tạo work order từ request.
  - Gán technician và theo dõi tiến độ.
  - Ghi nhận chi phí và hóa đơn.
  - Work order có thể liên kết với booking.
- **Ưu tiên:** P2
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-073
- **Trạng thái:** Backlog

# 15. Epic 9 — Đánh giá và uy tín

## HB-080: Đánh giá homestay

- **User story:** Là khách, tôi muốn đánh giá homestay sau check-out để chia sẻ trải nghiệm cho người khác.
- **Mô tả:** Đánh giá theo điểm tổng và tiêu chí vệ sinh, vị trí, giao tiếp, đúng mô tả, giá trị.
- **Acceptance criteria:**
  - Chỉ guest có booking Completed mới đánh giá được.
  - Mỗi booking chỉ có một review.
  - Review hiển thị sau khi submit hoặc sau khi host phản hồi.
  - Có thể upload ảnh.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-061
- **Trạng thái:** Backlog

## HB-081: Phản hồi đánh giá

- **User story:** Là chủ nhà, tôi muốn phản hồi đánh giá để giải thích hoặc cảm ơn khách.
- **Mô tả:** Host reply review một lần.
- **Acceptance criteria:**
  - Host phản hồi được review của listing mình.
  - Mỗi review chỉ có một phản hồi.
  - Phản hồi hiển thị công khai.
- **Ưu tiên:** P1
- **Ước lượng:** 3 SP
- **Phụ thuộc:** HB-080
- **Trạng thái:** Backlog

## HB-082: Đánh giá khách

- **User story:** Là chủ nhà, tôi muốn đánh giá khách để giúp các chủ nhà khác ra quyết định.
- **Mô tả:** Host đánh giá guest sau check-out.
- **Acceptance criteria:**
  - Host đánh giá được guest của booking Completed.
  - Mỗi booking chỉ có một review từ host.
  - Review có thể hiển thị sau khi guest đánh giá hoặc theo chính sách nền tảng.
- **Ưu tiên:** P1
- **Ước lượng:** 3 SP
- **Phụ thuộc:** HB-061
- **Trạng thái:** Backlog

## HB-083: Báo cáo review

- **User story:** Là người dùng, tôi muốn báo cáo review vi phạm để nền tảng xử lý.
- **Mô tả:** Báo cáo nội dung spam, lừa đảo, xúc phạm hoặc sai sự thật.
- **Acceptance criteria:**
  - Người dùng gửi được report với lý do.
  - Admin xem và xử lý report.
  - Review có thể ẩn/xóa nếu vi phạm.
- **Ưu tiên:** P1
- **Ước lượng:** 3 SP
- **Phụ thuộc:** HB-080
- **Trạng thái:** Backlog

# 16. Epic 10 — Dashboard và báo cáo

## HB-090: Dashboard chủ nhà

- **User story:** Là chủ nhà, tôi muốn xem tổng quan hiệu suất để biết listing đang hoạt động tốt hay không.
- **Mô tả:** Hiển thị listing, booking, doanh thu, occupancy, cancellation, upcoming check-in.
- **Acceptance criteria:**
  - Hiển thị số listing Active.
  - Hiển thị booking upcoming/completed/cancelled.
  - Hiển thị doanh thu theo kỳ.
  - Hiển thị occupancy rate.
- **Ưu tiên:** P1
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-033, HB-040
- **Trạng thái:** Backlog

## HB-091: Báo cáo doanh thu

- **User story:** Là chủ nhà, tôi muốn xem doanh thu theo listing và thời gian để quản lý kinh doanh.
- **Mô tả:** Báo cáo gross revenue, net revenue, platform fee, refund, payout.
- **Acceptance criteria:**
  - Lọc theo ngày, tháng, listing.
  - Hiển thị gross/net revenue.
  - Hiển thị refund và platform fee.
  - Xuất Excel/PDF.
- **Ưu tiên:** P1
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-040, HB-043
- **Trạng thái:** Backlog

## HB-092: Báo cáo occupancy

- **User story:** Là chủ nhà, tôi muốn xem tỷ lệ lấp đầy để tối ưu giá và lịch.
- **Mô tả:** Tính occupancy theo số đêm đã đặt / tổng số đêm khả dụng trong kỳ.
- **Acceptance criteria:**
  - Hiển thị occupancy theo tháng/listing.
  - Hiển thị số đêm trống.
  - Hiển thị booking length trung bình.
- **Ưu tiên:** P2
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-090
- **Trạng thái:** Backlog

## HB-093: Báo cáo vận hành

- **User story:** Là chủ nhà, tôi muốn xem hiệu suất vệ sinh và bảo trì để cải thiện chất lượng dịch vụ.
- **Mô tả:** Báo cáo thời gian dọn, chi phí, work order và sự cố.
- **Acceptance criteria:**
  - Hiển thị số task vệ sinh hoàn thành/trễ.
  - Hiển thị chi phí vệ sinh và sửa chữa.
  - Hiển thị work order theo trạng thái.
- **Ưu tiên:** P2
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-070, HB-073
- **Trạng thái:** Backlog

# 17. Epic 11 — Quản trị nền tảng

## HB-100: Admin dashboard

- **User story:** Là admin, tôi muốn xem tổng quan nền tảng để theo dõi hoạt động và phát hiện vấn đề.
- **Mô tả:** Hiển thị users, listings, bookings, revenue, cancellations, pending reviews.
- **Acceptance criteria:**
  - Hiển thị số liệu theo kỳ.
  - Hiển thị listing chờ duyệt.
  - Hiển thị booking và doanh thu.
  - Hiển thị tranh chấp/khiếu nại.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Trạng thái:** Backlog

## HB-101: Quản lý người dùng

- **User story:** Là admin, tôi muốn quản lý người dùng để xử lý vi phạm và hỗ trợ tài khoản.
- **Mô tả:** Xem, tìm kiếm, khóa/mở khóa, xóa hoặc gán vai trò.
- **Acceptance criteria:**
  - Admin tìm kiếm user theo email/phone/name.
  - Admin khóa/mở khóa user.
  - Mọi thay đổi được ghi audit log.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-005
- **Trạng thái:** Backlog

## HB-102: Quản lý listing

- **User story:** Là admin, tôi muốn quản lý listing để kiểm duyệt và xử lý vi phạm.
- **Mô tả:** Xem, tìm kiếm, duyệt, từ chối, ẩn hoặc xóa listing.
- **Acceptance criteria:**
  - Admin xem chi tiết listing.
  - Admin duyệt/từ chối/ẩn listing.
  - Host nhận thông báo khi listing bị thay đổi trạng thái.
- **Ưu tiên:** P0
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-017, HB-018
- **Trạng thái:** Backlog

## HB-103: Quản lý booking và tranh chấp

- **User story:** Là admin, tôi muốn quản lý booking và tranh chấp để bảo vệ quyền lợi các bên.
- **Mô tả:** Xem booking, refund, dispute, cancel và xử lý khiếu nại.
- **Acceptance criteria:**
  - Admin xem chi tiết booking và payment.
  - Admin có thể tạo refund thủ công trong trường hợp đặc biệt.
  - Mọi action được ghi audit log.
- **Ưu tiên:** P1
- **Ước lượng:** 8 SP
- **Phụ thuộc:** HB-040, HB-043
- **Trạng thái:** Backlog

## HB-104: Cấu hình hệ thống

- **User story:** Là admin, tôi muốn cấu hình danh mục và tham số hệ thống để vận hành linh hoạt.
- **Mô tả:** Cấu hình thành phố, tiện ích, loại homestay, phí nền tảng, cancellation policy, ngôn ngữ.
- **Acceptance criteria:**
  - Admin CRUD danh mục.
  - Thay đổi cấu hình ảnh hưởng đến hệ thống.
  - Có audit log.
- **Ưu tiên:** P1
- **Ước lượng:** 5 SP
- **Trạng thái:** Backlog

# 18. Epic 12 — Bảo mật và nền tảng

## HB-110: Bảo mật dữ liệu

- **User story:** Là nền tảng, tôi muốn bảo vệ dữ liệu nhạy cảm để giảm rủi ro rò rỉ thông tin.
- **Mô tả:** Mã hóa dữ liệu, phân quyền, audit log, rate limiting, input validation.
- **Acceptance criteria:**
  - Dữ liệu nhạy cảm được mã hóa hoặc hash.
  - API có authentication/authorization.
  - Có rate limiting cho auth và booking.
  - Có audit log cho hành động quan trọng.
- **Ưu tiên:** P0
- **Ước lượng:** 8 SP
- **Trạng thái:** Backlog

## HB-111: SEO cơ bản

- **User story:** Là chủ nhà, tôi muốn listing được index tốt để tăng traffic organic.
- **Mô tả:** URL thân thiện, meta tags, sitemap, schema markup, canonical.
- **Acceptance criteria:**
  - Listing có URL SEO-friendly.
  - Có meta title/description.
  - Có sitemap.xml.
  - Có structured data cho accommodation.
- **Ưu tiên:** P2
- **Ước lượng:** 5 SP
- **Phụ thuộc:** HB-023
- **Trạng thái:** Backlog

## HB-112: Đa ngôn ngữ

- **User story:** Là khách quốc tế, tôi muốn dùng nền tảng bằng tiếng Anh để hiểu thông tin booking.
- **Mô tả:** Hỗ trợ tiếng Việt và tiếng Anh cho UI, email và nội dung hệ thống.
- **Acceptance criteria:**
  - Người dùng chọn ngôn ngữ.
  - UI hiển thị đúng ngôn ngữ.
  - Email/notification theo ngôn ngữ.
- **Ưu tiên:** P3
- **Ước lượng:** 8 SP
- **Trạng thái:** Backlog

# 19. MVP Scope

## MVP phải có — P0

- Đăng ký, đăng nhập, hồ sơ người dùng.
- RBAC cơ bản.
- Tạo listing, upload ảnh, tiện ích, quy tắc, vị trí.
- Thiết lập giá, phí, cancellation policy, check-in/check-out.
- Quản lý availability và block date.
- Tìm kiếm, filter, trang chi tiết.
- Availability check, chống double-book, tạo booking.
- Giữ chỗ tạm thời, instant book.
- Thanh toán, webhook, hóa đơn cơ bản.
- Hủy booking và refund.
- Thông báo email/in-app.
- Check-in/check-out.
- Tạo task vệ sinh và checklist cơ bản.
- Đánh giá homestay.
- Admin dashboard, duyệt listing, quản lý user/listing.
- Bảo mật cơ bản.

## MVP nên có — P1

- Bản đồ tìm kiếm.
- Wishlist.
- Gợi ý homestay tương tự.
- Chat cơ bản.
- Xác minh chủ nhà.
- Hủy booking bởi host.
- Hóa đơn PDF.
- Payout cho host.
- Phân công housekeeper.
- Maintenance request.
- Host dashboard và báo cáo doanh thu.
- Phản hồi review, host review guest, report review.
- Quản lý booking/tranh chấp và cấu hình hệ thống.

## Sau MVP — P2/P3

- Mã giảm giá.
- Tin nhắn tự động.
- Digital welcome book.
- Biên bản hiện trạng.
- Check-in sớm/check-out muộn.
- Work order.
- Báo cáo occupancy và vận hành.
- SEO nâng cao.
- Đa ngôn ngữ.
- Channel manager, OTA integration, dynamic pricing, smart lock, affiliate.

# 20. Sprint Plan đề xuất

## Sprint 1 — Nền tảng và listing

- HB-001, HB-002, HB-003, HB-005.
- HB-010, HB-011, HB-012, HB-013, HB-014, HB-015, HB-016, HB-017.
- HB-018, HB-101, HB-102.

**Mục tiêu:** Chủ nhà có thể đăng homestay, thiết lập giá/lịch và admin có thể duyệt listing.

## Sprint 2 — Booking và thanh toán

- HB-020, HB-021, HB-023.
- HB-030, HB-031, HB-032, HB-033, HB-034, HB-035.
- HB-040, HB-041, HB-043.
- HB-051.

**Mục tiêu:** Khách có thể tìm, đặt và thanh toán homestay; hệ thống khóa lịch và xử lý refund cơ bản.

## Sprint 3 — Vận hành và trải nghiệm

- HB-036, HB-037, HB-042, HB-044.
- HB-050, HB-060, HB-061.
- HB-070, HB-071, HB-072, HB-073.
- HB-080, HB-081, HB-082, HB-083.

**Mục tiêu:** Hoàn thiện vòng đời booking, check-in/check-out, vệ sinh, bảo trì và đánh giá.

## Sprint 4 — Dashboard và mở rộng

- HB-022, HB-024, HB-025.
- HB-038, HB-052, HB-053, HB-062, HB-063, HB-074.
- HB-090, HB-091, HB-092, HB-093.
- HB-100, HB-103, HB-104, HB-110, HB-111.

**Mục tiêu:** Hoàn thiện dashboard, báo cáo, trải nghiệm khám phá và các tính năng vận hành nâng cao.

# 21. Luồng demo MVP

1. Chủ nhà đăng ký và tạo homestay.
2. Chủ nhà upload ảnh, thiết lập giá, tiện ích, quy tắc và lịch availability.
3. Admin duyệt listing.
4. Khách tìm “Đà Lạt, 2 khách, 2 đêm”.
5. Khách lọc theo giá, tiện ích và đánh giá.
6. Khách xem chi tiết, chọn ngày và thấy breakdown giá.
7. Khách đặt phòng và thanh toán.
8. Hệ thống khóa lịch, gửi xác nhận và tạo housekeeping task.
9. Chủ nhà nhận booking, chat với khách và xem thông tin check-in.
10. Khách check-in, check-out.
11. Housekeeper hoàn thành checklist vệ sinh.
12. Khách đánh giá homestay.
13. Chủ nhà xem dashboard: booking, doanh thu, occupancy và payout.

# 22. Metrics thành công

- Số listing Active.
- Số booking Confirmed.
- Tỷ lệ booking thành công / lượt xem trang chi tiết.
- Tỷ lệ hủy phòng.
- Tỷ lệ thanh toán thành công.
- Occupancy rate.
- Average Daily Rate (ADR).
- Revenue per Available Room (RevPAR).
- Thời gian phản hồi trung bình của host.
- Tỷ lệ housekeeping task hoàn thành trước check-in tiếp theo.
- Điểm đánh giá trung bình.
- Tỷ lệ khách quay lại đặt phòng.
