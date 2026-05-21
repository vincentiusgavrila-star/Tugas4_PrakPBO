-- phpMyAdmin SQL Dump
-- Database: movie_db

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

-- Buat database jika belum ada
CREATE DATABASE IF NOT EXISTS `movie_db`
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE `movie_db`;

--
-- Struktur tabel `movie`
--
CREATE TABLE IF NOT EXISTS `movie` (
  `id`        int(11)      NOT NULL,
  `judul`     varchar(30)  NOT NULL,
  `alur`      double       NOT NULL,
  `penokohan` double       NOT NULL,
  `akting`    double       NOT NULL,
  `nilai`     double       NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Data awal
--
INSERT INTO `movie` (`id`, `judul`, `alur`, `penokohan`, `akting`, `nilai`) VALUES
(1,  'bebas',      4.5, 4, 5, 4.5),
(11, 'kepompong',  7,   9, 6, 7.333333333333333);

--
-- Index untuk tabel `movie`
--
ALTER TABLE `movie`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT untuk tabel `movie`
--
ALTER TABLE `movie`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
