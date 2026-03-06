CREATE TABLE IF NOT EXISTS surat_pernyataan_jangan_dilakukan_resusitasi (
    no_surat VARCHAR(20) NOT NULL,
    no_rawat VARCHAR(17) NOT NULL,
    tanggal DATE NOT NULL,
    nip_saksi_rs VARCHAR(20) NOT NULL,
    saksi_rs VARCHAR(100) NOT NULL,
    kd_dokter VARCHAR(20) NOT NULL,
    nm_dokter VARCHAR(100) NOT NULL,
    PRIMARY KEY (no_surat),
    KEY idx_spjdr_no_rawat (no_rawat),
    KEY idx_spjdr_tanggal (tanggal)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
