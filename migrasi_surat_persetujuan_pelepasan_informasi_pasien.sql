CREATE TABLE IF NOT EXISTS surat_persetujuan_pelepasan_informasi_pasien (
    no_surat VARCHAR(20) NOT NULL,
    no_rawat VARCHAR(17) NOT NULL,
    tanggal DATE NOT NULL,
    nip_saksi_rs VARCHAR(20) NOT NULL,
    saksi_rs VARCHAR(100) NOT NULL,
    nip_petugas_rm VARCHAR(20) NOT NULL,
    petugas_rm VARCHAR(100) NOT NULL,
    PRIMARY KEY (no_surat),
    KEY idx_sppip_no_rawat (no_rawat),
    KEY idx_sppip_tanggal (tanggal)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

