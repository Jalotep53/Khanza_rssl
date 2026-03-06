-- Tabel baru untuk form rekam medis: RMLembarPemberianInformasi

CREATE TABLE IF NOT EXISTS `rm_lembar_pemberian_informasi` (
  `no_surat` varchar(20) NOT NULL,
  `no_rawat` varchar(17) NOT NULL,
  `tanggalperiksa` date NOT NULL,
  `tanggal_jam` datetime NOT NULL,
  `nama_pengantar` varchar(200) NOT NULL,
  `nip_petugas` varchar(20) NOT NULL,
  `petugas` varchar(150) NOT NULL,
  `informasi_diberikan` varchar(200) NOT NULL,
  `evaluasi` varchar(200) NOT NULL,
  `keterangan_lain` text,
  PRIMARY KEY (`no_surat`),
  KEY `no_rawat` (`no_rawat`),
  KEY `nip_petugas` (`nip_petugas`),
  CONSTRAINT `rm_lpi_reg_periksa_fk`
    FOREIGN KEY (`no_rawat`) REFERENCES `reg_periksa` (`no_rawat`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `rm_lpi_petugas_fk`
    FOREIGN KEY (`nip_petugas`) REFERENCES `petugas` (`nip`)
    ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
