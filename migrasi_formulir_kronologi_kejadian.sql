CREATE TABLE IF NOT EXISTS formulir_kronologi_kejadian (
    no_surat VARCHAR(20) NOT NULL,
    no_rawat VARCHAR(17) NOT NULL,
    tanggal DATE NOT NULL,
    nama_korban VARCHAR(100) NOT NULL,
    tgl_lahir DATE NOT NULL,
    umur VARCHAR(10) NOT NULL,
    tanggal_kejadian DATE NOT NULL,
    waktu_setempat TIME NOT NULL,
    tempat_kejadian VARCHAR(150) NOT NULL,
    kronologis TEXT NOT NULL,
    nip_petugas_rs VARCHAR(20) NOT NULL,
    petugas_rs VARCHAR(100) NOT NULL,
    PRIMARY KEY (no_surat),
    KEY idx_fkk_no_rawat (no_rawat),
    KEY idx_fkk_tanggal (tanggal)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
