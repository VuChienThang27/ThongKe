-- Khởi tạo cơ sở dữ liệu cho hệ thống quản lý thư viện
CREATE DATABASE IF NOT EXISTS library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE library_db;

-- 1. Bảng Book (Đầu sách)
CREATE TABLE IF NOT EXISTS Book (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    barcode VARCHAR(255) NOT NULL UNIQUE,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    publicationYear INT NULL,
    price INT NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    description TEXT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. Bảng Reader (Độc giả / Bạn đọc)
CREATE TABLE IF NOT EXISTS Reader (
    idCard INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    dob VARCHAR(15) NULL,
    address VARCHAR(255) NULL,
    phone VARCHAR(20) NULL,
    barcode varchar(255) NOT NULL UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. Bảng Staff (Nhân viên thư viện)
CREATE TABLE IF NOT EXISTS Staff (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    fullName VARCHAR(255) NOT NULL,
    title VARCHAR(100) NOT NULL,
    tel VARCHAR(20) NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. Bảng Borrowed (Phiếu mượn sách)
CREATE TABLE IF NOT EXISTS Borrowed (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    BorrowDate VARCHAR(255) NOT NULL, 
    Amount INT NOT NULL DEFAULT 0,
    ReaderidCard INT NOT NULL,
    FOREIGN KEY (ReaderidCard) REFERENCES Reader(idCard) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. Bảng BorrowedItem (Chi tiết từng cuốn sách được mượn)
CREATE TABLE IF NOT EXISTS BorrowedItem (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL, 
    idBorrowed INT NOT NULL,
    idBook INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    FOREIGN KEY (idBorrowed) REFERENCES Borrowed(ID) ON DELETE CASCADE,
    FOREIGN KEY (idBook) REFERENCES Book(ID) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- CHÈN DỮ LIỆU ĐỂ KIỂM THỬ TÍCH HỢP (MOCK DATA)
INSERT INTO Staff (username, password, fullName, title, tel) VALUES 
('thuthu1', '123456', 'Nguyễn Thị Thủ Thư', 'Thủ thư', '0988111222');

INSERT INTO Book (barcode, title, author, publicationYear, price, quantity, description) VALUES 
('9786041112221', 'Lập trình hướng đối tượng Java', 'Nguyễn Văn A', 2021, 120000, 10, 'Giáo trình OOP'),
('9786041112222', 'Cơ sở dữ liệu quan hệ MySQL', 'Trần Thị B', 2020, 95000, 8, 'Học SQL');

INSERT INTO Reader (name, dob, address, phone, barcode) VALUES 
('Vũ Dũng', '12/05/2004', 'Hà Nội', '0987654321', 'DG001');

INSERT INTO Borrowed (BorrowDate, Amount, ReaderidCard) VALUES ('15/01/2026', 2, 1);

INSERT INTO BorrowedItem (name, status, idBorrowed, idBook, quantity) VALUES 
('Lập trình hướng đối tượng Java', 'returned', 1, 1, 1),
('Cơ sở dữ liệu quan hệ MySQL', 'returned', 1, 2, 1);