-- Script tao CSDL qlsv va bang sv (tuong thich cho ca Bai 1 va Bai 2)
CREATE SCHEMA IF NOT EXISTS `qlsv` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `qlsv`;

CREATE TABLE IF NOT EXISTS `sv` (
    `MASV` VARCHAR(16) NOT NULL,
    `HoDem` VARCHAR(48) NOT NULL,
    `tenSV` VARCHAR(16) NOT NULL,
    `telSV` VARCHAR(16) NULL,
    `emailSV` VARCHAR(64) NULL,
    PRIMARY KEY (`MASV`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
