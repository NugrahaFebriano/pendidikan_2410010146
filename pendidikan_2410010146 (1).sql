-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 04, 2026 at 10:34 AM
-- Server version: 5.7.39
-- PHP Version: 8.3.11

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pendidikan_2410010146`
--

-- --------------------------------------------------------

--
-- Table structure for table `guru`
--

CREATE TABLE `guru` (
  `nip` varchar(20) NOT NULL,
  `nm_guru` varchar(100) NOT NULL,
  `tgl_lahir` date DEFAULT NULL,
  `tmpt_lahir` varchar(50) DEFAULT NULL,
  `jns_kelamin` enum('Laki-laki','Perempuan') DEFAULT NULL,
  `alamat` text,
  `agama` varchar(20) DEFAULT NULL,
  `no_tlp` varchar(20) DEFAULT NULL,
  `foto_guru` varchar(255) DEFAULT NULL,
  `status_pribadi` varchar(30) DEFAULT NULL,
  `status_jabatan` varchar(50) DEFAULT NULL,
  `nm_pt` varchar(100) DEFAULT NULL,
  `jurusan` varchar(100) DEFAULT NULL,
  `thn_lulus` year(4) DEFAULT NULL,
  `jabatan` varchar(50) DEFAULT NULL,
  `tgl_update` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `guru`
--

INSERT INTO `guru` (`nip`, `nm_guru`, `tgl_lahir`, `tmpt_lahir`, `jns_kelamin`, `alamat`, `agama`, `no_tlp`, `foto_guru`, `status_pribadi`, `status_jabatan`, `nm_pt`, `jurusan`, `thn_lulus`, `jabatan`, `tgl_update`) VALUES
('2015020001', 'Muhammad Ali', '1991-09-17', 'Jakarta', 'Laki-laki', 'Mekar Jaya, Tangerang', 'Islam', '081300000001', NULL, 'Menikah', 'Tetap', 'STMIK Nusamandiri', 'Sistem Informasi', 2015, 'Guru Mapel', '2026-09-29 17:15:10'),
('2015020002', 'Ahmad Fauzi', '1990-03-15', 'Jakarta', 'Laki-laki', 'Mekar Jaya, Tangerang', 'Islam', '081300000002', NULL, 'Menikah', 'Tetap', 'STMIK Nusamandiri', 'Sistem Informasi', 2014, 'Guru Mapel', '2026-10-07 17:21:39');

-- --------------------------------------------------------

--
-- Table structure for table `jadwal`
--

CREATE TABLE `jadwal` (
  `id_jadwal` int(10) UNSIGNED NOT NULL,
  `jam` varchar(20) NOT NULL,
  `hari` enum('Senin','Selasa','Rabu','Kamis','Jumat','Sabtu') NOT NULL,
  `kelas` varchar(10) NOT NULL,
  `tgl_update_jadwal` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `nip` varchar(20) NOT NULL,
  `nis` varchar(20) DEFAULT NULL,
  `kd_mp` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `jadwal`
--

INSERT INTO `jadwal` (`id_jadwal`, `jam`, `hari`, `kelas`, `tgl_update_jadwal`, `nip`, `nis`, `kd_mp`) VALUES
(1, '07.00-08.30', 'Senin', 'X A', '2026-09-29 17:15:10', '2015020001', NULL, '113'),
(2, '08.30-10.00', 'Selasa', 'X A', '2026-10-07 17:21:40', '2015020002', NULL, '120'),
(3, '08.30-10.00', 'Selasa', 'X A', '2026-10-16 16:42:28', '2015020002', NULL, '120'),
(4, '08.30-10.00', 'Selasa', 'X A', '2026-10-16 16:45:24', '2015020002', NULL, '120'),
(5, '08.30-10.00', 'Selasa', 'X A', '2026-11-11 10:52:16', '2015020002', NULL, '120'),
(6, '08.30-10.00', 'Selasa', 'X A', '2026-12-01 20:57:29', '2015020002', NULL, '120'),
(7, '08.30-10.00', 'Selasa', 'X A', '2026-12-01 20:57:47', '2015020002', NULL, '120'),
(8, '08.30-10.00', 'Selasa', 'X A', '2026-12-02 21:33:02', '2015020002', NULL, '120');

-- --------------------------------------------------------

--
-- Table structure for table `mata_pelajaran`
--

CREATE TABLE `mata_pelajaran` (
  `kd_mp` varchar(10) NOT NULL,
  `nm_mp` varchar(100) NOT NULL,
  `tgl_update_mp` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `mata_pelajaran`
--

INSERT INTO `mata_pelajaran` (`kd_mp`, `nm_mp`, `tgl_update_mp`) VALUES
('105', 'Tikom', '2026-09-29 17:15:10'),
('107', 'Bahasa Indonesia', '2026-09-29 17:15:10'),
('113', 'Matematika', '2026-09-29 17:15:10'),
('120', 'Bahasa Inggris', '2026-10-07 17:21:37');

-- --------------------------------------------------------

--
-- Table structure for table `nilai`
--

CREATE TABLE `nilai` (
  `id_nilai` int(10) UNSIGNED NOT NULL,
  `kelas` varchar(10) DEFAULT NULL,
  `nilai_absen` decimal(5,2) DEFAULT '0.00',
  `nilai_tugas` decimal(5,2) DEFAULT '0.00',
  `nilai_uts` decimal(5,2) DEFAULT '0.00',
  `nilai_uas` decimal(5,2) DEFAULT '0.00',
  `nilai_rata` decimal(5,2) DEFAULT '0.00',
  `tgl_update_nilai` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `tampil` enum('Ya','Tidak') NOT NULL DEFAULT 'Tidak',
  `nis` varchar(20) NOT NULL,
  `kd_mp` varchar(10) NOT NULL,
  `nip` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `nilai`
--

INSERT INTO `nilai` (`id_nilai`, `kelas`, `nilai_absen`, `nilai_tugas`, `nilai_uts`, `nilai_uas`, `nilai_rata`, `tgl_update_nilai`, `tampil`, `nis`, `kd_mp`, `nip`) VALUES
(1, 'X A', '100.00', '80.00', '75.00', '85.00', '85.00', '2026-09-29 17:15:10', 'Ya', '11150001', '113', '2015020001'),
(2, 'X A', '100.00', '90.00', '80.00', '85.00', '88.75', '2026-10-07 17:21:40', 'Ya', '11150003', '120', '2015020002'),
(3, 'X A', '100.00', '90.00', '80.00', '85.00', '88.75', '2026-10-16 16:42:29', 'Ya', '11150003', '120', '2015020002'),
(4, 'X A', '100.00', '90.00', '80.00', '85.00', '88.75', '2026-10-16 16:45:25', 'Ya', '11150003', '120', '2015020002'),
(5, 'X A', '100.00', '90.00', '80.00', '85.00', '88.75', '2026-11-11 10:52:17', 'Ya', '11150003', '120', '2015020002'),
(6, 'X A', '100.00', '90.00', '80.00', '85.00', '88.75', '2026-12-01 20:57:30', 'Ya', '11150003', '120', '2015020002'),
(9, 'x a', '70.00', '60.00', '80.00', '70.00', '70.00', '2026-12-03 17:10:16', 'Ya', '2030300', '105', '2015020002');

-- --------------------------------------------------------

--
-- Table structure for table `siswa`
--

CREATE TABLE `siswa` (
  `nis` varchar(20) NOT NULL,
  `nm_siswa` varchar(100) NOT NULL,
  `tgl_lahir` date DEFAULT NULL,
  `tmpt_lahir` varchar(50) DEFAULT NULL,
  `jns_kelamin` enum('Laki-laki','Perempuan') DEFAULT NULL,
  `alamat` text,
  `no_tlp` varchar(20) DEFAULT NULL,
  `nm_orangtua` varchar(100) DEFAULT NULL,
  `kelas` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `siswa`
--

INSERT INTO `siswa` (`nis`, `nm_siswa`, `tgl_lahir`, `tmpt_lahir`, `jns_kelamin`, `alamat`, `no_tlp`, `nm_orangtua`, `kelas`) VALUES
('11150001', 'Siti Rohayah', '2002-12-20', 'Jakarta', 'Perempuan', 'Mekar Jaya, Tangerang', '081200000001', 'Bapak Rohman', 'X A'),
('11150002', 'Muhamad Zenal Arif', '2000-09-29', 'Tangerang', 'Laki-laki', 'Mekar Jaya, Tangerang', '081200000002', 'Bapak Arif', 'X A'),
('11150003', 'Budi Santoso', '2002-05-10', 'Tangerang', 'Laki-laki', 'Mekare, Tangerangg', '081200000003', 'Bapak Santoso', 'X A'),
('2030300', 'nama', '2002-12-20', 'mtw', 'Laki-laki', 'ngawi', '092929', 'rusdi', 'X A');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `guru`
--
ALTER TABLE `guru`
  ADD PRIMARY KEY (`nip`);

--
-- Indexes for table `jadwal`
--
ALTER TABLE `jadwal`
  ADD PRIMARY KEY (`id_jadwal`),
  ADD KEY `fk_jadwal_guru` (`nip`),
  ADD KEY `fk_jadwal_siswa` (`nis`),
  ADD KEY `fk_jadwal_mp` (`kd_mp`),
  ADD KEY `idx_jadwal_kelas` (`kelas`);

--
-- Indexes for table `mata_pelajaran`
--
ALTER TABLE `mata_pelajaran`
  ADD PRIMARY KEY (`kd_mp`);

--
-- Indexes for table `nilai`
--
ALTER TABLE `nilai`
  ADD PRIMARY KEY (`id_nilai`),
  ADD KEY `fk_nilai_mp` (`kd_mp`),
  ADD KEY `fk_nilai_guru` (`nip`),
  ADD KEY `idx_nilai_nis` (`nis`);

--
-- Indexes for table `siswa`
--
ALTER TABLE `siswa`
  ADD PRIMARY KEY (`nis`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `jadwal`
--
ALTER TABLE `jadwal`
  MODIFY `id_jadwal` int(10) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `nilai`
--
ALTER TABLE `nilai`
  MODIFY `id_nilai` int(10) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `jadwal`
--
ALTER TABLE `jadwal`
  ADD CONSTRAINT `fk_jadwal_guru` FOREIGN KEY (`nip`) REFERENCES `guru` (`nip`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_jadwal_mp` FOREIGN KEY (`kd_mp`) REFERENCES `mata_pelajaran` (`kd_mp`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_jadwal_siswa` FOREIGN KEY (`nis`) REFERENCES `siswa` (`nis`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Constraints for table `nilai`
--
ALTER TABLE `nilai`
  ADD CONSTRAINT `fk_nilai_guru` FOREIGN KEY (`nip`) REFERENCES `guru` (`nip`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_nilai_mp` FOREIGN KEY (`kd_mp`) REFERENCES `mata_pelajaran` (`kd_mp`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_nilai_siswa` FOREIGN KEY (`nis`) REFERENCES `siswa` (`nis`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
