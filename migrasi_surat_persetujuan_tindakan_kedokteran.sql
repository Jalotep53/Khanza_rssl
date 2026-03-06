ALTER TABLE surat_hamil
  ADD COLUMN untuk_dilakukan VARCHAR(200) NULL AFTER tanggalperiksa,
  ADD COLUMN terhadap VARCHAR(200) NULL AFTER untuk_dilakukan,
  ADD COLUMN nama VARCHAR(150) NULL AFTER terhadap,
  ADD COLUMN ttl_umur_jk VARCHAR(120) NULL AFTER nama,
  ADD COLUMN kamar VARCHAR(120) NULL AFTER ttl_umur_jk,
  ADD COLUMN kd_dokter VARCHAR(20) NULL AFTER kamar,
  ADD COLUMN nm_dokter VARCHAR(150) NULL AFTER kd_dokter,
  ADD COLUMN nip_pegawai VARCHAR(20) NULL AFTER nm_dokter,
  ADD COLUMN nm_pegawai VARCHAR(150) NULL AFTER nip_pegawai,
  ADD COLUMN keluarga_pasien VARCHAR(150) NULL AFTER nm_pegawai,
  ADD COLUMN saksi_pasien VARCHAR(150) NULL AFTER keluarga_pasien;

UPDATE surat_hamil
SET
  untuk_dilakukan = IFNULL(untuk_dilakukan,''),
  terhadap = IFNULL(terhadap,''),
  nama = IFNULL(nama,''),
  ttl_umur_jk = IFNULL(ttl_umur_jk,''),
  kamar = IFNULL(kamar,''),
  kd_dokter = IFNULL(kd_dokter,''),
  nm_dokter = IFNULL(nm_dokter,''),
  nip_pegawai = IFNULL(nip_pegawai,''),
  nm_pegawai = IFNULL(nm_pegawai,''),
  keluarga_pasien = IFNULL(keluarga_pasien,''),
  saksi_pasien = IFNULL(saksi_pasien,'');

ALTER TABLE surat_hamil DROP COLUMN hasilperiksa;
