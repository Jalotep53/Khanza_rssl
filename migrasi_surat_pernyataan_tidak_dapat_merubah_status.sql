-- Migrasi struktur tabel surat_pernyataan_tidak_dapat_merubah_status
-- Jalankan bagian ALTER TABLE jika tabel lama sudah ada.
-- Jalankan CREATE TABLE jika ingin membuat tabel dari awal.

ALTER TABLE surat_pernyataan_tidak_dapat_merubah_status
  CHANGE COLUMN rumah_sakit_peminjam jenis_bayar VARCHAR(200) NOT NULL,
  CHANGE COLUMN nip_petugas_pemberi nip_petugas_pendaftaran VARCHAR(20) NOT NULL,
  CHANGE COLUMN petugas_pemberi petugas_pendaftaran VARCHAR(150) NOT NULL,
  DROP COLUMN dokter_peminjam,
  DROP COLUMN untuk_keperluan,
  DROP COLUMN tanggung_jawab,
  DROP COLUMN peminjam,
  DROP COLUMN nip_petugas_penerima,
  DROP COLUMN petugas_penerima;

CREATE TABLE IF NOT EXISTS surat_pernyataan_tidak_dapat_merubah_status (
  no_surat VARCHAR(20) NOT NULL,
  no_rawat VARCHAR(17) NOT NULL,
  tanggalperiksa DATE NOT NULL,
  jenis_bayar VARCHAR(200) NOT NULL,
  nip_petugas_pendaftaran VARCHAR(20) NOT NULL,
  petugas_pendaftaran VARCHAR(150) NOT NULL,
  PRIMARY KEY (no_surat),
  KEY no_rawat (no_rawat),
  KEY nip_petugas_pendaftaran (nip_petugas_pendaftaran),
  CONSTRAINT surat_ptdms_reg_periksa_fk
    FOREIGN KEY (no_rawat) REFERENCES reg_periksa (no_rawat)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT surat_ptdms_petugas_fk
    FOREIGN KEY (nip_petugas_pendaftaran) REFERENCES petugas (nip)
    ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
