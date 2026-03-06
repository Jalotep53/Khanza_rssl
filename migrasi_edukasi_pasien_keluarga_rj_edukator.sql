-- Tambah kolom edukator dan kebutuhan edukasi pada tabel edukasi pasien keluarga rawat jalan
ALTER TABLE edukasi_pasien_keluarga_rj
  ADD COLUMN edukator VARCHAR(40) NULL AFTER topik_edukasi_hasil_layanan,
  ADD COLUMN kebutuhan_edukasi TEXT NULL AFTER edukator;
