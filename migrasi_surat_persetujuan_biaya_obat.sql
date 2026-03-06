CREATE TABLE IF NOT EXISTS surat_persetujuan_biaya_obat (
    no_surat VARCHAR(20) NOT NULL,
    no_rawat VARCHAR(17) NOT NULL,
    tanggal DATE NOT NULL,
    nip_petugas_farmasi VARCHAR(20) NOT NULL,
    petugas_farmasi VARCHAR(100) NOT NULL,
    nip_saksi_perawat VARCHAR(20) NOT NULL,
    saksi_perawat VARCHAR(100) NOT NULL,
    kd_obat VARCHAR(15) NOT NULL,
    nama_obat VARCHAR(100) NOT NULL,
    biaya DECIMAL(15,2) NOT NULL,
    keterangan VARCHAR(150) NOT NULL,
    PRIMARY KEY (no_surat),
    KEY idx_spbo_no_rawat (no_rawat),
    KEY idx_spbo_tanggal (tanggal),
    KEY idx_spbo_kd_obat (kd_obat)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
