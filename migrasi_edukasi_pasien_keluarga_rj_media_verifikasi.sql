-- Update tabel edukasi_pasien_keluarga_rj untuk Media, Hasil Verifikasi, Hambatan
ALTER TABLE edukasi_pasien_keluarga_rj
  ADD COLUMN metode_individual ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER kebutuhan_edukasi,
  ADD COLUMN metode_kelompok ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER metode_individual,
  ADD COLUMN metode_demonstrasi ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER metode_kelompok,
  ADD COLUMN metode_diskusi_tanya_jawab ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER metode_demonstrasi,
  ADD COLUMN media_leaflet ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER metode_diskusi_tanya_jawab,
  ADD COLUMN media_auditif ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER media_leaflet,
  ADD COLUMN media_visual ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER media_auditif,
  ADD COLUMN media_audiovisual ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER media_visual,
  ADD COLUMN hasil_verifikasi_mengerti ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER media_audiovisual,
  ADD COLUMN hasil_verifikasi_re_edukasi ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER hasil_verifikasi_mengerti,
  ADD COLUMN hasil_verifikasi_re_demonstrasi ENUM('Ya','Tidak') NOT NULL DEFAULT 'Tidak' AFTER hasil_verifikasi_re_edukasi,
  ADD COLUMN hambatan VARCHAR(500) NOT NULL DEFAULT '' AFTER hasil_verifikasi_re_demonstrasi,
  ADD COLUMN intervensi_hambatan VARCHAR(500) NOT NULL DEFAULT '' AFTER hambatan;

-- Perubahan tipe kolom agar mendukung input multiline yang lebih panjang
ALTER TABLE edukasi_pasien_keluarga_rj
  MODIFY COLUMN hambatan TEXT NOT NULL,
  MODIFY COLUMN intervensi_hambatan TEXT NOT NULL;
