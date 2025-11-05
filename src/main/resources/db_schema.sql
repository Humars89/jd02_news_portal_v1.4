-- Создание базы данных для jd2_news_portal
-- Используйте эту схему для соответствия с кодом проекта

CREATE DATABASE IF NOT EXISTS jd2_news_portal CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE jd2_news_portal;

-- Таблица ролей
CREATE TABLE IF NOT EXISTS roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Таблица статусов пользователей
CREATE TABLE IF NOT EXISTS user_status (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_status VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Таблица статусов новостей
CREATE TABLE IF NOT EXISTS news_status (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Таблица пользователей
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    roles_id INT NOT NULL,
    user_status_id INT NOT NULL,
    date_registration DATE NOT NULL,
    FOREIGN KEY (roles_id) REFERENCES roles(id),
    FOREIGN KEY (user_status_id) REFERENCES user_status(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Таблица деталей пользователей
CREATE TABLE IF NOT EXISTS user_details (
    users_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    FOREIGN KEY (users_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Таблица новостей (ВАЖНО: поле называется idnews, а не id!)
CREATE TABLE IF NOT EXISTS news (
    idnews INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    brief TEXT NOT NULL,
    cont_path VARCHAR(255),
    publish_date DATE NOT NULL,
    news_status_id INT NOT NULL,
    FOREIGN KEY (news_status_id) REFERENCES news_status(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
