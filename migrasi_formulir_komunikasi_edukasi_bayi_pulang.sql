-- Formulir Komunikasi Edukasi Bayi Pulang
-- Uraian sekarang dipilih dari combo "Uraian Penjelasan/Isi Komunikasi".
-- Jalankan CREATE TABLE untuk instalasi baru, atau ALTER TABLE untuk database lama.

CREATE TABLE IF NOT EXISTS formulir_komunikasi_edukasi_bayi_pulang (
  no_surat VARCHAR(20) NOT NULL,
  no_rawat VARCHAR(17) NOT NULL,
  tanggalperiksa DATE NOT NULL,
  tanggal_jam_input DATETIME NOT NULL,
  uraian_isi_komunikasi VARCHAR(700) NOT NULL,
  nip_petugas_pendaftaran VARCHAR(20) NOT NULL,
  petugas_pendaftaran VARCHAR(150) NOT NULL,
  PRIMARY KEY (no_surat),
  KEY no_rawat (no_rawat),
  KEY nip_petugas_pendaftaran (nip_petugas_pendaftaran),
  CONSTRAINT fk_fkebp_reg_periksa
    FOREIGN KEY (no_rawat) REFERENCES reg_periksa (no_rawat)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_fkebp_petugas
    FOREIGN KEY (nip_petugas_pendaftaran) REFERENCES petugas (nip)
    ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

-- Untuk database yang sudah ada:
ALTER TABLE formulir_komunikasi_edukasi_bayi_pulang
  MODIFY uraian_isi_komunikasi VARCHAR(700) NOT NULL;
