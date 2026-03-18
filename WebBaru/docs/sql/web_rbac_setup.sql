-- RBAC WebBaru (non-intrusif, prefix web_)
-- Aman untuk database existing karena tidak mengubah tabel lama

CREATE TABLE IF NOT EXISTS `web_users` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(60) NOT NULL,
  `display_name` VARCHAR(120) DEFAULT NULL,
  `is_active` TINYINT(1) NOT NULL DEFAULT 1,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_web_users_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `web_roles` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `role_code` VARCHAR(50) NOT NULL,
  `role_name` VARCHAR(120) NOT NULL,
  `is_active` TINYINT(1) NOT NULL DEFAULT 1,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_web_roles_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `web_permissions` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `permission_code` VARCHAR(80) NOT NULL,
  `permission_name` VARCHAR(150) NOT NULL,
  `is_active` TINYINT(1) NOT NULL DEFAULT 1,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_web_permissions_code` (`permission_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `web_role_permissions` (
  `role_id` BIGINT UNSIGNED NOT NULL,
  `permission_id` BIGINT UNSIGNED NOT NULL,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`role_id`, `permission_id`),
  CONSTRAINT `fk_web_role_permissions_role`
    FOREIGN KEY (`role_id`) REFERENCES `web_roles` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_web_role_permissions_permission`
    FOREIGN KEY (`permission_id`) REFERENCES `web_permissions` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `web_user_roles` (
  `user_id` BIGINT UNSIGNED NOT NULL,
  `role_id` BIGINT UNSIGNED NOT NULL,
  `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`, `role_id`),
  CONSTRAINT `fk_web_user_roles_user`
    FOREIGN KEY (`user_id`) REFERENCES `web_users` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_web_user_roles_role`
    FOREIGN KEY (`role_id`) REFERENCES `web_roles` (`id`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `web_roles` (`role_code`, `role_name`, `is_active`)
VALUES
  ('SUPERADMIN', 'Super Admin Web', 1),
  ('PENDAFTARAN', 'Petugas Pendaftaran', 1),
  ('FARMASI', 'Petugas Farmasi', 1),
  ('DOKTER', 'Dokter', 1),
  ('KASIR', 'Kasir', 1)
ON DUPLICATE KEY UPDATE
  `role_name` = VALUES(`role_name`),
  `is_active` = VALUES(`is_active`);

INSERT INTO `web_permissions` (`permission_code`, `permission_name`, `is_active`)
VALUES
  ('dashboard.view', 'Lihat Dashboard', 1),
  ('registrasi.access', 'Akses Registrasi', 1),
  ('rawatjalan.access', 'Akses Rawat Jalan', 1),
  ('rawatinap.access', 'Akses Rawat Inap', 1),
  ('farmasi.access', 'Akses Farmasi', 1),
  ('laporan.access', 'Akses Laporan', 1),
  ('tracker.access', 'Akses Tracker SQL', 1),
  ('bridging.bpjs.access', 'Akses Bridging BPJS', 1),
  ('vclaim.bpjs.access', 'Akses VClaim BPJS', 1),
  ('sep.print.access', 'Akses Cetak SEP', 1),
  ('menu.modul.access', 'Akses Menu Modul Penting', 1),
  ('backend.admin.access', 'Akses Backend Admin', 1),
  ('billing.ralan.access', 'Akses Billing Rawat Jalan', 1),
  ('berkas.rm.access', 'Akses Berkas RM', 1),
  ('menu.catalog.access', 'Akses Katalog Menu', 1),
  ('legacy.scan.access', 'Akses Legacy Scan', 1),
  ('legacy.module.access', 'Akses Legacy Module', 1),
  ('konfigurasi.access', 'Akses Konfigurasi', 1)
ON DUPLICATE KEY UPDATE
  `permission_name` = VALUES(`permission_name`),
  `is_active` = VALUES(`is_active`);

INSERT IGNORE INTO `web_role_permissions` (`role_id`, `permission_id`)
SELECT r.id, p.id
FROM web_roles r
CROSS JOIN web_permissions p
WHERE r.role_code = 'SUPERADMIN';

INSERT INTO `web_users` (`username`, `display_name`, `is_active`)
VALUES ('rssl054', 'rssl054', 1)
ON DUPLICATE KEY UPDATE
  `display_name` = VALUES(`display_name`),
  `is_active` = VALUES(`is_active`);

INSERT IGNORE INTO `web_user_roles` (`user_id`, `role_id`)
SELECT u.id, r.id
FROM web_users u
INNER JOIN web_roles r ON r.role_code = 'SUPERADMIN'
WHERE u.username = 'rssl054';
