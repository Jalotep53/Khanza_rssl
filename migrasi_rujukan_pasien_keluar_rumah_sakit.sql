-- Migrasi tabel Rujukan Pasien Keluar Rumah Sakit
-- Menyalin struktur tabel dari edukasi_pasien_keluarga_rj agar kompatibel dengan form baru.
CREATE TABLE IF NOT EXISTS rujukan_pasien_keluar_rumah_sakit LIKE edukasi_pasien_keluarga_rj;
