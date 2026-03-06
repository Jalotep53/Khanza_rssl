CREATE TABLE IF NOT EXISTS surat_formalin_permintaan_sendiri (
    no_surat VARCHAR(20) NOT NULL,
    no_rawat VARCHAR(17) NOT NULL,
    tanggal DATE NOT NULL,
    nip_pemulasaran VARCHAR(20) NOT NULL,
    petugas_pemulasaran VARCHAR(100) NOT NULL,
    takaran_formalin VARCHAR(60) NOT NULL,
    nip_saksi_rs VARCHAR(20) NOT NULL,
    saksi_rs VARCHAR(100) NOT NULL,
    PRIMARY KEY (no_surat),
    KEY idx_sfps_no_rawat (no_rawat),
    KEY idx_sfps_tanggal (tanggal)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
