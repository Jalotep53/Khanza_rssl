<?php

declare(strict_types=1);

$config = require __DIR__ . '/../config/database.php';
$dsn = sprintf(
    'mysql:host=%s;port=%s;dbname=%s;charset=%s',
    $config['host'],
    $config['port'],
    $config['database'],
    $config['charset']
);

$sqlFile = __DIR__ . '/../docs/sql/web_rbac_setup.sql';
if (!is_file($sqlFile)) {
    fwrite(STDERR, "SQL file not found: {$sqlFile}\n");
    exit(1);
}

$raw = file_get_contents($sqlFile);
if ($raw === false) {
    fwrite(STDERR, "Failed to read SQL file\n");
    exit(1);
}

$cleanLines = [];
foreach (preg_split('/\R/', $raw) ?: [] as $line) {
    $trimmed = ltrim($line);
    if (str_starts_with($trimmed, '--')) {
        continue;
    }
    $cleanLines[] = $line;
}
$cleanSql = implode("\n", $cleanLines);
$statements = array_filter(array_map('trim', preg_split('/;\s*(?:\R|$)/', $cleanSql) ?: []));

try {
    $pdo = new PDO($dsn, $config['username'], $config['password'], [
        PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION,
        PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC,
    ]);

    foreach ($statements as $stmt) {
        if ($stmt !== '') {
            $pdo->exec($stmt);
        }
    }

    $check = $pdo->query(
        "SELECT
            (SELECT COUNT(*) FROM web_users WHERE username='rssl054') AS user_count,
            (SELECT COUNT(*)
             FROM web_user_roles ur
             INNER JOIN web_users u ON u.id = ur.user_id
             INNER JOIN web_roles r ON r.id = ur.role_id
             WHERE u.username='rssl054' AND r.role_code='SUPERADMIN') AS role_map"
    )->fetch();

    echo "RBAC setup complete\n";
    echo 'user_count=' . (int)($check['user_count'] ?? 0) . "\n";
    echo 'role_map=' . (int)($check['role_map'] ?? 0) . "\n";
} catch (Throwable $e) {
    fwrite(STDERR, 'RBAC setup failed: ' . $e->getMessage() . "\n");
    exit(1);
}
