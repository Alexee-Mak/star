DROP DATABASE IF EXISTS `lab6_db`;

/* создание новой базы данных */
CREATE DATABASE `lab6_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

/* использование в качестве текущей только что созданной базы данных */
USE `lab6_db`;

/* принудительно устанавливаем кодировку клиентского соединения */
SET NAMES utf8mb4;


/* таблица пользователей */
CREATE TABLE `users` (
    `id`       INT NOT NULL AUTO_INCREMENT,
    `login`    VARCHAR(100) NOT NULL UNIQUE,
    `password` VARCHAR(255) NOT NULL,
    `role`     VARCHAR(50) NOT NULL DEFAULT 'USER',
    PRIMARY KEY (`id`)
) ENGINE=INNODB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

/* таблица проектов */
CREATE TABLE `projects` (
    `id`            INT NOT NULL AUTO_INCREMENT,
    `name`          VARCHAR(255) NOT NULL,
    `customer`      VARCHAR(255) NOT NULL,
    `programmers_count` INT NOT NULL DEFAULT 0,
    `start_date`    DATE NOT NULL,
    `end_date`      DATE NOT NULL,
    PRIMARY KEY (`id`),
    CHECK (`end_date` > `start_date`)
) ENGINE=INNODB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

/* таблица программистов */
CREATE TABLE `programmers` (
    `id`              INT NOT NULL AUTO_INCREMENT,
    `project_id`      INT NULL,
    `last_name`       VARCHAR(100) NOT NULL,
    `first_name`      VARCHAR(100) NOT NULL,
    `middle_name`     VARCHAR(100),
    `pr_role`         VARCHAR(100) NOT NULL,
    `start_date`      DATE NOT NULL,
    `end_date`        DATE NOT NULL,
    `money`           DECIMAL(10,2) NOT NULL,
    `full_time`       BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`id`),
    FOREIGN KEY (`project_id`) REFERENCES `projects`(`id`) ON DELETE SET NULL,
    CHECK (`end_date` > `start_date`)
) ENGINE=INNODB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

/* вставка тестовых данных */
INSERT INTO `users` (`login`, `password`, `role`) VALUES
('admin', 'admin123', 'ADMIN'),
('manager', 'manager123', 'MANAGER'),
('user1', 'user123', 'USER');

INSERT INTO `projects` (`name`, `customer`, `start_date`, `end_date`) VALUES
('RaG система', 'Васся Пупкин Старший', '2025-01-10', '2025-12-20'),
('Brawl Stars', 'Илка', '2025-02-01', '2025-08-15');

INSERT INTO `programmers` (`project_id`, `last_name`, `first_name`, `middle_name`, `pr_role`, `start_date`, `end_date`, `money`, `full_time`) VALUES
(1, 'Петров', 'Иван', 'Алексеевич', 'разработчик', '2025-01-15', '2025-06-01', 500.00, TRUE),
(1, 'Сидорова', 'Иван', 'Алексеевич', 'Тестировщик', '2025-01-20', '2025-12-20', 300.00, FALSE),
(2, 'Кузнечик', 'Егор', 'Батькович', 'старший разработчик', '2025-02-05', '2025-08-15', 999.00, TRUE),
(2, 'Петров', 'Станислав', 'Сергеевич', 'разработчик', '2025-02-05', '2025-08-14', 600.00, TRUE),
(2, 'Маршушевский', 'Мирослав', 'Сергеевич', 'тестировщик', '2025-02-15', '2025-08-13', 100.00, TRUE);