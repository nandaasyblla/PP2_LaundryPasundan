DROP DATABASE IF EXISTS laundry_pasundan;
CREATE DATABASE laundry_pasundan;
USE laundry_pasundan;

CREATE TABLE pengguna (
  id_pengguna INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role ENUM('ADMIN','PELANGGAN') NOT NULL
);

CREATE TABLE pelanggan (
  id_pelanggan INT AUTO_INCREMENT PRIMARY KEY,
  id_pengguna INT NULL UNIQUE,
  nama VARCHAR(100) NOT NULL,
  no_telp VARCHAR(15) NOT NULL UNIQUE,
  alamat VARCHAR(255) NOT NULL,
  FOREIGN KEY (id_pengguna) REFERENCES pengguna(id_pengguna)
);

CREATE TABLE layanan (
  id_layanan INT AUTO_INCREMENT PRIMARY KEY,
  jenis ENUM('REGULER','EKSPRESS') NOT NULL UNIQUE,
  harga_per_kg DECIMAL(10,2) NOT NULL CHECK (harga_per_kg > 0),
  lama_hari INT NOT NULL
);

CREATE TABLE transaksi (
  id_transaksi INT AUTO_INCREMENT PRIMARY KEY,
  no_nota VARCHAR(20) NOT NULL UNIQUE,
  id_pelanggan INT NOT NULL,
  id_layanan INT NOT NULL,
  id_admin INT NOT NULL,
  berat DECIMAL(5,2) NOT NULL CHECK (berat > 0),
  harga_per_kg DECIMAL(10,2) NOT NULL,
  total DECIMAL(12,2) NOT NULL,
  dibayar DECIMAL(12,2) NOT NULL,
  tgl_bayar DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  tgl_masuk DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  status ENUM('DITERIMA','DICUCI','DISETRIKA','SIAP','DIAMBIL') NOT NULL DEFAULT 'DITERIMA',
  tgl_ambil DATETIME NULL,
  CHECK (dibayar >= total),
  FOREIGN KEY (id_pelanggan) REFERENCES pelanggan(id_pelanggan),
  FOREIGN KEY (id_layanan) REFERENCES layanan(id_layanan),
  FOREIGN KEY (id_admin) REFERENCES pengguna(id_pengguna)
);

CREATE TABLE riwayat_status (
  id_riwayat INT AUTO_INCREMENT PRIMARY KEY,
  id_transaksi INT NOT NULL,
  status ENUM('DITERIMA','DICUCI','DISETRIKA','SIAP','DIAMBIL') NOT NULL,
  waktu DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  id_admin INT NOT NULL,
  UNIQUE (id_transaksi, status),
  FOREIGN KEY (id_transaksi) REFERENCES transaksi(id_transaksi),
  FOREIGN KEY (id_admin) REFERENCES pengguna(id_pengguna)
);

-- Akun uji: admin / 089 dan budi1 / 123456
INSERT INTO pengguna VALUES
(1,'admin','bGF1bmRyeXBhc3VuZGFuMQ==:z1K58kLCTKkVPke9A5uqyoSxelYCtw3knu7yR0+Lp9Q=','ADMIN'),
(2,'budi1','bGF1bmRyeXBhc3VuZGFuMg==:/X5Q10qEFfGNSg+VgrOILaOk3YUeMHMdmgYWXsMTm30=','PELANGGAN');
INSERT INTO pelanggan VALUES (1,2,'Budi Santoso','081200000001','Jl. Contoh No. 1');
INSERT INTO layanan VALUES (1,'REGULER',7000,3),(2,'EKSPRESS',12000,1);
INSERT INTO transaksi (no_nota,id_pelanggan,id_layanan,id_admin,berat,harga_per_kg,total,dibayar)
VALUES ('LP-0001',1,1,1,3,7000,21000,21000);
INSERT INTO riwayat_status (id_transaksi,status,id_admin) VALUES (1,'DITERIMA',1);