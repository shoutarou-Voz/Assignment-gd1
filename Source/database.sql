-- ============================================================
-- DATABASE: OE_Entertainment
-- SQL Server 2022  (T-SQL)
-- ============================================================

-- Tạo database (chạy lệnh này với quyền sa hoặc sysadmin)
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'OE_Entertainment')
BEGIN
    CREATE DATABASE OE_Entertainment
        COLLATE Vietnamese_CI_AS;
END
GO

USE OE_Entertainment;
GO

-- ============================================================
-- DROP bảng cũ nếu cần chạy lại script
-- ============================================================
IF OBJECT_ID('dbo.Share',    'U') IS NOT NULL DROP TABLE dbo.Share;
IF OBJECT_ID('dbo.Favorite', 'U') IS NOT NULL DROP TABLE dbo.Favorite;
IF OBJECT_ID('dbo.Video',    'U') IS NOT NULL DROP TABLE dbo.Video;
IF OBJECT_ID('dbo.Users',    'U') IS NOT NULL DROP TABLE dbo.Users;
GO

-- ============================================================
-- BẢNG: Users (Người dùng)
-- Lưu ý: dùng "Users" thay "User" vì "User" là từ khóa T-SQL
-- ============================================================
CREATE TABLE Users (
    Id        NVARCHAR(36)   NOT NULL PRIMARY KEY,
    Username  NVARCHAR(50)   NOT NULL UNIQUE,
    Password  NVARCHAR(255)  NOT NULL,           -- lưu dạng MD5 hex (32 ký tự)
    Email     NVARCHAR(100)  NOT NULL UNIQUE,
    Fullname  NVARCHAR(100)  NOT NULL,
    Admin     BIT            NOT NULL DEFAULT 0, -- 0=Customer, 1=Admin
    Active    BIT            NOT NULL DEFAULT 1
);
GO

-- ============================================================
-- BẢNG: Video (Tiểu phẩm hài)
-- ============================================================
CREATE TABLE Video (
    Id          NVARCHAR(36)   NOT NULL PRIMARY KEY,
    YoutubeId   NVARCHAR(20)   NOT NULL,
    Title       NVARCHAR(200)  NOT NULL,
    Poster      NVARCHAR(300)  NOT NULL,
    Views       INT            NOT NULL DEFAULT 0,
    Description NVARCHAR(MAX),
    Active      BIT            NOT NULL DEFAULT 1
);
GO

-- ============================================================
-- BẢNG: Favorite (Tiểu phẩm yêu thích)
-- ============================================================
CREATE TABLE Favorite (
    Id        BIGINT         NOT NULL IDENTITY(1,1) PRIMARY KEY,
    UserId    NVARCHAR(36)   NOT NULL,
    VideoId   NVARCHAR(36)   NOT NULL,
    LikeDate  DATETIME       NOT NULL DEFAULT GETDATE(),
    CONSTRAINT FK_Fav_User  FOREIGN KEY (UserId)  REFERENCES Users(Id) ON DELETE CASCADE,
    CONSTRAINT FK_Fav_Video FOREIGN KEY (VideoId) REFERENCES Video(Id) ON DELETE CASCADE,
    CONSTRAINT UQ_Favorite  UNIQUE (UserId, VideoId)
);
GO

-- ============================================================
-- BẢNG: Share (Chia sẻ tiểu phẩm)
-- ============================================================
CREATE TABLE Share (
    Id          BIGINT         NOT NULL IDENTITY(1,1) PRIMARY KEY,
    UserId      NVARCHAR(36)   NOT NULL,
    VideoId     NVARCHAR(36)   NOT NULL,
    Emails      NVARCHAR(MAX)  NOT NULL,
    ShareDate   DATETIME       NOT NULL DEFAULT GETDATE(),
    CONSTRAINT FK_Share_User  FOREIGN KEY (UserId)  REFERENCES Users(Id) ON DELETE CASCADE,
    CONSTRAINT FK_Share_Video FOREIGN KEY (VideoId) REFERENCES Video(Id) ON DELETE CASCADE
);
GO

-- ============================================================
-- DỮ LIỆU MẪU — Users
-- Password lưu dạng MD5 (plain text tương ứng ghi chú bên cạnh)
-- admin123 -> MD5 = 0192023a7bbd73250516f069df18b500
-- 123456   -> MD5 = e10adc3949ba59abbe56e057f20f883e
-- ============================================================
INSERT INTO Users (Id, Username, Password, Email, Fullname, Admin, Active) VALUES
('u001', 'admin',  'admin123', 'admin@oe.com',    N'Quản trị viên', 1, 1),
('u002', 'teonv',   '123456',   'teonv@gmail.com', N'Nguyễn Văn Tèo', 0, 1),
('u003', 'anhnt',   '111111',   'anhnt@gmail.com', N'Nguyễn Thị Ánh', 0, 1),
('u004', 'binhpv',  '222222',   'binhpv@gmail.com',N'Phạm Văn Bình', 0, 1),
('u005', 'cuong',   '333333',   'cuong@gmail.com', N'Trần Văn Cường', 0, 1);
GO

-- ============================================================
-- DỮ LIỆU MẪU — Video
-- ============================================================
INSERT INTO Video (Id, YoutubeId, Title, Poster, Views, Description, Active) VALUES
('v001', 'kPa7bsKwL-c', N'Die With A Smile',
'https://img.youtube.com/vi/kPa7bsKwL-c/hqdefault.jpg',520,
N'Lady Gaga & Bruno Mars - Die With A Smile',1),

('v002', 'knW7-x7Y7RE', N'Hãy Trao Cho Anh',
'https://img.youtube.com/vi/knW7-x7Y7RE/hqdefault.jpg',520,
N'Sơn Tùng M-TP ft. Snoop Dogg - Hãy Trao Cho Anh',1),

('v003', 'kJQP7kiw5Fk', N'Despacito',
    'https://img.youtube.com/vi/kJQP7kiw5Fk/hqdefault.jpg', 380,
    N'Luis Fonsi ft. Daddy Yankee - Despacito', 1),

('v004', '9bZkp7q19f0', N'Gangnam Style',
    'https://img.youtube.com/vi/9bZkp7q19f0/hqdefault.jpg', 310,
    N'PSY - Gangnam Style', 1),

('v005', 'JGwWNGJdvx8', N'Shape of You',
    'https://img.youtube.com/vi/JGwWNGJdvx8/hqdefault.jpg', 280,
    N'Ed Sheeran - Shape of You', 1),

('v006', 'RgKAFK5djSk', N'See You Again',
    'https://img.youtube.com/vi/RgKAFK5djSk/hqdefault.jpg', 250,
    N'Wiz Khalifa ft. Charlie Puth - See You Again', 1),

('v007', 'OPf0YbXqDm0', N'Uptown Funk',
    'https://img.youtube.com/vi/OPf0YbXqDm0/hqdefault.jpg', 200,
    N'Mark Ronson ft. Bruno Mars - Uptown Funk', 1),

('v008', 'hT_nvWreIhg', N'Blank Space',
    'https://img.youtube.com/vi/hT_nvWreIhg/hqdefault.jpg', 175,
    N'Taylor Swift - Blank Space', 1),

('v009', 'CevxZvSJLk8', N'Roar',
    'https://img.youtube.com/vi/CevxZvSJLk8/hqdefault.jpg', 150,
    N'Katy Perry - Roar', 1),

('v010', 'e-ORhEE9VVg', N'Shake It Off',
    'https://img.youtube.com/vi/e-ORhEE9VVg/hqdefault.jpg', 120,
    N'Taylor Swift - Shake It Off', 1),

('v011', 'fJ9rUzIMcZQ', N'Bohemian Rhapsody',
    'https://img.youtube.com/vi/fJ9rUzIMcZQ/hqdefault.jpg', 100,
    N'Queen - Bohemian Rhapsody', 1),

('v012', 'YQHsXMglC9A', N'Hello',
    'https://img.youtube.com/vi/YQHsXMglC9A/hqdefault.jpg', 80,
    N'Adele - Hello', 1);
GO

-- ============================================================
-- DỮ LIỆU MẪU — Favorite
-- ============================================================
INSERT INTO Favorite (UserId, VideoId, LikeDate) VALUES
('u002', 'v001', '2024-01-15 10:00:00'),
('u002', 'v002', '2024-01-16 11:00:00'),
('u002', 'v003', '2024-02-01 09:00:00'),
('u003', 'v001', '2024-01-20 14:00:00'),
('u003', 'v004', '2024-02-10 16:00:00'),
('u004', 'v001', '2024-03-05 08:00:00'),
('u004', 'v002', '2024-03-06 09:00:00'),
('u005', 'v003', '2024-03-10 10:00:00');
GO

-- ============================================================
-- DỮ LIỆU MẪU — Share
-- ============================================================
INSERT INTO Share (UserId, VideoId, Emails, ShareDate) VALUES
('u002', 'v001', 'poly@gmail.com,friend@yahoo.com', '2024-01-16 10:30:00'),
('u002', 'v002', 'sister@gmail.com',                '2024-01-17 11:00:00'),
('u003', 'v001', 'mom@gmail.com',                   '2024-01-21 15:00:00'),
('u004', 'v003', 'dad@gmail.com,bro@gmail.com',     '2024-03-07 10:00:00');
GO

