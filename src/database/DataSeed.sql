-- ==========================================================
-- SCRIPT CHÈN DỮ LIỆU MẪU (EXTENDED SEED DATA) CHO COSTUMERENTALDB
-- Cơ sở dữ liệu: Hệ thống quản lý thuê/trả trang phục
-- ==========================================================

USE costume;

SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE tblReturnCollateral;
TRUNCATE TABLE tblReturnError;
TRUNCATE TABLE tblReturnCostume;
TRUNCATE TABLE tblRentalError;
TRUNCATE TABLE tblRentedCostume;
TRUNCATE TABLE tblRentalCollateral;
TRUNCATE TABLE tblBill;
TRUNCATE TABLE tblRentaling;
TRUNCATE TABLE tblCollateral;
TRUNCATE TABLE tblError;
TRUNCATE TABLE tblStaff;
TRUNCATE TABLE tblCustomer;
TRUNCATE TABLE tblCostume;
SET FOREIGN_KEY_CHECKS = 1;

-- ==========================================================
-- 1. TẠO DỮ LIỆU CHO CÁC BẢNG ĐỘC LẬP
-- ==========================================================

-- Bảng danh mục trang phục (tblCostume) - 15 records
INSERT INTO tblCostume (ID, name, model, category, rentalPrice, stockQuantity, availableQuantity) VALUES
                                                                                                      (1, 'Áo dài truyền thống nữ dáng xưa', 'AD-01', 'Truyền thống', 150000, 20, 15),
                                                                                                      (2, 'Áo dài cách tân nam họa tiết rồng', 'AD-02', 'Truyền thống', 180000, 15, 10),
                                                                                                      (3, 'Váy dạ hội đỏ kim sa trễ vai', 'DH-01', 'Dạ hội', 350000, 10, 8),
                                                                                                      (4, 'Bộ Vest nam Hàn Quốc lịch lãm đen', 'V-01', 'Hiện đại', 250000, 20, 18),
                                                                                                      (5, 'Cổ phục Nhật Bình thời Nguyễn', 'CP-01', 'Cổ trang', 300000, 5, 4),
                                                                                                      (6, 'Hanbok Hàn Quốc hoa văn hoàng gia', 'HQ-01', 'Quốc tế', 200000, 10, 8),
                                                                                                      (7, 'Kimono Nhật Bản truyền thống', 'NB-01', 'Quốc tế', 220000, 8, 5),
                                                                                                      (8, 'Váy cưới công chúa đính đá', 'VC-01', 'Cưới hỏi', 800000, 3, 2),
                                                                                                      (9, 'Vest chú rể trắng cổ điển', 'V-02', 'Cưới hỏi', 400000, 5, 4),
                                                                                                      (10, 'Mascot Gấu Brown', 'MC-01', 'Mascot', 150000, 2, 2),
                                                                                                      (11, 'Áo bà ba Nam Bộ nâu', 'BB-01', 'Truyền thống', 80000, 30, 25),
                                                                                                      (12, 'Trang phục dân tộc H''Mông', 'DT-01', 'Dân tộc', 120000, 15, 15),
                                                                                                      (13, 'Váy dạ hội đuôi cá sequin bạc', 'DH-02', 'Dạ hội', 450000, 5, 3),
                                                                                                      (14, 'Sườn xám Thượng Hải xẻ tà', 'SX-01', 'Quốc tế', 160000, 12, 10),
                                                                                                      (15, 'Trang phục múa lân sư rồng', 'ML-01', 'Biểu diễn', 500000, 4, 3);

-- Bảng khách hàng (tblCustomer) - 10 records
INSERT INTO tblCustomer (ID, address, fullName, tel, email, idCard) VALUES
                                                                        (1, 'Số 12 Ngõ 45 Cầu Giấy, Hà Nội', 'Nguyễn Văn Trung', '0912345678', 'trung.nv@gmail.com', '001201002345'),
                                                                        (2, '123 Lê Lợi, Quận 1, TP. Hồ Chí Minh', 'Trần Thị Hương', '0987654321', 'huong.tt@yahoo.com', '002203004567'),
                                                                        (3, 'Phường Xuân Khánh, Cần Thơ', 'Lê Hoàng Nam', '0905123456', 'nam.lh@hotmail.com', '003202007890'),
                                                                        (4, '45 Lê Duẩn, Đà Nẵng', 'Phạm Minh Tuyết', '0934888999', 'tuyet.pm@outlook.com', '004204001122'),
                                                                        (5, 'Ký túc xá khu A, ĐHQG HCM', 'Đinh Văn Khoa', '0977112233', 'khoa.dinh@sv.edu.vn', '005205112233'),
                                                                        (6, 'Ngõ 102 Trường Chinh, Hà Nội', 'Vũ Bích Ngọc', '0966445566', 'ngoc.vu@gmail.com', '001206445566'),
                                                                        (7, 'Đường 3/2, Quận 10, TP.HCM', 'Bùi Tấn Phát', '0922334455', 'phat.bui@yahoo.com', '002207334455'),
                                                                        (8, 'Trần Phú, Nha Trang', 'Ngô Thanh Vân', '0988556677', 'van.ngo@hotmail.com', '006208556677'),
                                                                        (9, 'Lê Hoàn, Thanh Hóa', 'Lý Quốc Huy', '0944667788', 'huy.ly@gmail.com', '007209667788'),
                                                                        (10, 'Nguyễn Du, Đà Lạt', 'Hồ Bích Trâm', '0911778899', 'tram.ho@outlook.com', '008210778899');

-- Bảng nhân viên (tblStaff) - 5 recordstblstaff
INSERT INTO tblStaff (ID, name, role, username, password) VALUES
                                                              (1, 'Nguyễn Minh Quân', 'manager', 'manager', '123456'),
                                                              (2, 'Lê Thị Mai', 'cashier', 'cashier1', '123456'),
                                                              (3, 'Trần Hoàng Long', 'warehouse', 'warehouse1', '123456'),
                                                              (4, 'Phạm Thu Hà', 'cashier', 'cashier2', '123456');

-- Bảng danh mục lỗi/phạt (tblError) - 8 records
INSERT INTO tblError (ID, name, defaultFine) VALUES
                                                 (1, 'Rách nhỏ / Sứt chỉ đường may', 50000),
                                                 (2, 'Vết bẩn cứng đầu (mực, rượu vang, dầu mỡ)', 100000),
                                                 (3, 'Hỏng dây kéo khóa / Mất cúc áo', 30000),
                                                 (4, 'Mất phụ kiện đi kèm (mấn, thắt lưng, trâm)', 150000),
                                                 (5, 'Rách lớn / Hỏng hoàn toàn trang phục', 500000),
                                                 (6, 'Quá hạn trả đồ (tính theo ngày)', 50000),
                                                 (7, 'Cháy sém (do bàn là/thuốc lá)', 300000),
                                                 (8, 'Mất trang phục', 1000000);

-- Bảng tài sản thế chấp (tblCollateral) - 5 records
INSERT INTO tblCollateral (ID, status, type, value) VALUES
                                                        (1, 'Sẵn sàng', 'Căn cước công dân (CCCD)', 0),
                                                        (2, 'Sẵn sàng', 'Tiền mặt ký quỹ', 1000000),
                                                        (3, 'Sẵn sàng', 'Bằng lái xe (GPLX)', 0),
                                                        (4, 'Sẵn sàng', 'Hộ chiếu (Passport)', 0),
                                                        (5, 'Sẵn sàng', 'Thẻ sinh viên', 0);


-- ==========================================
-- 2. TẠO DỮ LIỆU CHO CÁC BẢNG CÓ KHÓA NGOẠI
-- ==========================================

-- Bảng giao dịch thuê (tblRentaling) - 6 recordstblstaff
INSERT INTO tblRentaling (ID, rentalDate, note, staffID, customerID) VALUES
                                                                         (1, '2026-05-15', 'Khách thuê chụp ảnh kỷ yếu đại học', 2, 1),
                                                                         (2, '2026-05-18', 'Khách thuê đi dự tiệc cưới tối', 2, 2),
                                                                         (3, '2026-05-20', 'Khách thuê biểu diễn văn nghệ', 3, 3),
                                                                         (4, '2026-05-21', 'Sinh viên thuê đồ múa lân', 2, 5),
                                                                         (5, '2026-05-22', 'Cô dâu chú rể thuê đồ cưới', 4, 8),
                                                                         (6, '2026-05-22', 'Thuê áo bà ba diễn kịch', 2, 10);

-- Bảng hóa đơn thanh toán (tblBill) - 4 records (2 đơn chưa trả đồ nên chưa có bill hoặc mới cọc)
INSERT INTO tblBill (ID, paymentDate, totalAmount, paymentType, note, staffID) VALUES
                                                                                   (1, '2026-05-17', 450000, 'Tiền mặt', 'Thanh toán khi trả đồ - Giao dịch hoàn tất', 2),
                                                                                   (2, '2026-05-20', 450000, 'Chuyển khoản', 'Khách làm bẩn đồ nên có tính thêm phí phạt', 2),
                                                                                   (3, '2026-05-20', 300000, 'Ví điện tử Momo', 'Thanh toán trước tiền thuê gốc', 3),
                                                                                   (4, '2026-05-23', 500000, 'Chuyển khoản', 'Thanh toán múa lân', 4);

-- Bảng chi tiết tài sản thế chấp khi thuê (tblRentalCollateral) - 7 records
INSERT INTO tblRentalCollateral (ID, amount, quantity, note, status, rentalingID, collateralID) VALUES
                                                                                                    (1, 0, 1, 'Giữ CCCD gốc của Nguyễn Văn Trung', 'Đã trả lại', 1, 1),
                                                                                                    (2, 1000000, 1, 'Khách đặt cọc 1 triệu tiền mặt', 'Đã trả lại', 2, 2),
                                                                                                    (3, 0, 1, 'Giữ GPLX của Lê Hoàng Nam', 'Đang giữ', 3, 3),
                                                                                                    (4, 0, 1, 'Thẻ sinh viên ĐHQG', 'Đã trả lại', 4, 5),
                                                                                                    (5, 5000000, 1, 'Cọc tiền mặt giá trị cao cho đồ cưới', 'Đang giữ', 5, 2),
                                                                                                    (6, 0, 1, 'Giữ CCCD của cô dâu', 'Đang giữ', 5, 1),
                                                                                                    (7, 0, 1, 'Giữ Passport', 'Đang giữ', 6, 4);

-- Bảng chi tiết trang phục được thuê (tblRentedCostume) - 8 records
INSERT INTO tblRentedCostume (ID, rentalDate, expectedReturnDate, pricePerDay, quantity, note, costumeID, rentalingID) VALUES
                                                                                                                           (1, '2026-05-15', '2026-05-17', 150000, 2, 'Thuê 2 bộ Áo dài truyền thống nữ', 1, 1),
                                                                                                                           (2, '2026-05-18', '2026-05-20', 350000, 1, 'Thuê 1 chiếc Váy dạ hội đỏ kim sa', 3, 2),
                                                                                                                           (3, '2026-05-20', '2026-05-22', 300000, 1, 'Thuê 1 bộ Cổ phục Nhật Bình', 5, 3),
                                                                                                                           (4, '2026-05-21', '2026-05-23', 500000, 1, 'Thuê múa lân', 15, 4),
                                                                                                                           (5, '2026-05-22', '2026-05-25', 800000, 1, 'Váy cưới', 8, 5),
                                                                                                                           (6, '2026-05-22', '2026-05-25', 400000, 1, 'Vest cưới', 9, 5),
                                                                                                                           (7, '2026-05-22', '2026-05-24', 80000, 5, 'Áo bà ba cho đội kịch', 11, 6),
                                                                                                                           (8, '2026-05-20', '2026-05-22', 250000, 1, 'Vest nam cho MC', 4, 3);

-- Bảng ghi nhận lỗi lúc thuê (nếu có lỗi từ trước hoặc phát sinh) - 2 records
INSERT INTO tblRentalError (ID, note, rentedCostumeID, errorID) VALUES
                                                                    (1, 'Váy dạ hội có sẵn một vết xước nhỏ ở tà dưới (không tính phí khách)', 2, 1),
                                                                    (2, 'Mũ múa lân bị sứt nhẹ sơn', 4, 1);

-- Bảng chi tiết trả trang phục (tblReturnCostume) - 3 records (Các đơn 3, 5, 6 chưa trả)
INSERT INTO tblReturnCostume (ID, quantity, returnDate, note, rentedCostumeID, billID) VALUES
                                                                                           (1, 2, '2026-05-17', 'Trả đủ số lượng, đồ sạch sẽ', 1, 1),
                                                                                           (2, 1, '2026-05-20', 'Trả đồ đúng hẹn nhưng dính bẩn', 2, 2),
                                                                                           (3, 1, '2026-05-23', 'Trả đồ múa lân', 4, 4);

-- Bảng chi tiết lỗi phát sinh lúc trả đồ (tblReturnError) - 2 records
INSERT INTO tblReturnError (ID, actualFine, note, returnCostumeID, errorID) VALUES
                                                                                (1, 100000, 'Thu phí tẩy rửa vết bẩn', 2, 2),
                                                                                (2, 30000, 'Rớt 1 nút áo trên đầu lân', 3, 3);

-- Bảng chi tiết hoàn trả tài sản thế chấp (tblReturnCollateral) - 3 records
INSERT INTO tblReturnCollateral (ID, returnedAmount, remainingAmount, note, status, returnDate, rentalCollateralID, billID) VALUES
                                                                                                                                (1, 0, 0, 'Đã bàn giao lại CCCD', 'Đã hoàn trả', '2026-05-17', 1, 1),
                                                                                                                                (2, 900000, 100000, 'Khấu trừ 100k tiền phạt', 'Đã hoàn trả', '2026-05-20', 2, 2),
                                                                                                                                (3, 0, 0, 'Trả lại thẻ sinh viên', 'Đã hoàn trả', '2026-05-23', 4, 4);