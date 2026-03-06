CREATE TABLE IF NOT EXISTS surat_masuk_perawatan_titipan_pasien (
    no_surat VARCHAR(20) NOT NULL,
    no_rawat VARCHAR(17) NOT NULL,
    tanggal DATE NOT NULL,
    nip_saksi_rs VARCHAR(20) NOT NULL,
    saksi_rs VARCHAR(100) NOT NULL,
    kamar_kelas_perawatan VARCHAR(100) NOT NULL,
    kamar_kelas_dititipkan VARCHAR(100) NOT NULL,
    PRIMARY KEY (no_surat),
    KEY idx_smptp_no_rawat (no_rawat),
    KEY idx_smptp_tanggal (tanggal)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
