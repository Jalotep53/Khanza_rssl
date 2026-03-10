ALTER TABLE `user`
  ADD COLUMN IF NOT EXISTS surat_menu_keterangan enum('true','false') DEFAULT NULL AFTER surat_keterangan_layak_terbang,
  ADD COLUMN IF NOT EXISTS surat_menu_persetujuan enum('true','false') DEFAULT NULL AFTER surat_menu_keterangan,
  ADD COLUMN IF NOT EXISTS surat_menu_permintaan enum('true','false') DEFAULT NULL AFTER surat_menu_persetujuan,
  ADD COLUMN IF NOT EXISTS surat_menu_pernyataan enum('true','false') DEFAULT NULL AFTER surat_menu_permintaan,
  ADD COLUMN IF NOT EXISTS surat_menu_penolakan enum('true','false') DEFAULT NULL AFTER surat_menu_pernyataan,
  ADD COLUMN IF NOT EXISTS surat_keterangan_sehat_1 enum('true','false') DEFAULT NULL AFTER surat_menu_penolakan,
  ADD COLUMN IF NOT EXISTS surat_keterangan_sehat_2 enum('true','false') DEFAULT NULL AFTER surat_keterangan_sehat_1,
  ADD COLUMN IF NOT EXISTS surat_keterangan_sehat_3 enum('true','false') DEFAULT NULL AFTER surat_keterangan_sehat_2,
  ADD COLUMN IF NOT EXISTS surat_persetujuan_tindakan_dokter enum('true','false') DEFAULT NULL AFTER surat_keterangan_sehat_3,
  ADD COLUMN IF NOT EXISTS surat_persetujuan_pelepasan_informasi_pasien enum('true','false') DEFAULT NULL AFTER surat_persetujuan_tindakan_dokter,
  ADD COLUMN IF NOT EXISTS surat_persetujuan_biaya_obat enum('true','false') DEFAULT NULL AFTER surat_persetujuan_pelepasan_informasi_pasien,
  ADD COLUMN IF NOT EXISTS surat_permintaan_second_opinion enum('true','false') DEFAULT NULL AFTER surat_persetujuan_biaya_obat,
  ADD COLUMN IF NOT EXISTS surat_formalin_permintaan_sendiri enum('true','false') DEFAULT NULL AFTER surat_permintaan_second_opinion,
  ADD COLUMN IF NOT EXISTS surat_permintaan_kegiatan_kerohanian enum('true','false') DEFAULT NULL AFTER surat_formalin_permintaan_sendiri,
  ADD COLUMN IF NOT EXISTS surat_pernyataan_tidak_dapat_merubah_status enum('true','false') DEFAULT NULL AFTER surat_permintaan_kegiatan_kerohanian,
  ADD COLUMN IF NOT EXISTS surat_pernyataan_penolakan_rawat_inap enum('true','false') DEFAULT NULL AFTER surat_pernyataan_tidak_dapat_merubah_status,
  ADD COLUMN IF NOT EXISTS surat_pernyataan_jangan_dilakukan_resusitasi enum('true','false') DEFAULT NULL AFTER surat_pernyataan_penolakan_rawat_inap;

UPDATE `user`
SET
  surat_menu_keterangan = IF(
    IFNULL(surat_sakit,'false')='true' OR
    IFNULL(surat_bebas_tbc,'false')='true' OR
    IFNULL(surat_keterangan_sehat,'false')='true' OR
    IFNULL(surat_bebas_narkoba,'false')='true' OR
    IFNULL(surat_keterangan_rawat_inap,'false')='true' OR
    IFNULL(surat_keterangan_covid,'false')='true' OR
    IFNULL(surat_keterangan_layak_terbang,'false')='true' OR
    IFNULL(surat_bebas_tato,'false')='true',
    'true','false'
  ),
  surat_menu_persetujuan = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_menu_permintaan = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_menu_pernyataan = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_menu_penolakan = IF(
    IFNULL(persetujuan_penolakan_tindakan,'false')='true' OR
    IFNULL(penolakan_anjuran_medis,'false')='true',
    'true','false'
  ),
  surat_keterangan_sehat_1 = IF(IFNULL(surat_keterangan_sehat,'false')='true','true','false'),
  surat_keterangan_sehat_2 = IF(IFNULL(surat_keterangan_sehat,'false')='true','true','false'),
  surat_keterangan_sehat_3 = IF(IFNULL(surat_keterangan_sehat,'false')='true','true','false'),
  surat_persetujuan_tindakan_dokter = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_persetujuan_pelepasan_informasi_pasien = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_persetujuan_biaya_obat = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_permintaan_second_opinion = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_formalin_permintaan_sendiri = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_permintaan_kegiatan_kerohanian = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_pernyataan_tidak_dapat_merubah_status = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_pernyataan_penolakan_rawat_inap = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false'),
  surat_pernyataan_jangan_dilakukan_resusitasi = IF(IFNULL(persetujuan_penolakan_tindakan,'false')='true','true','false');
