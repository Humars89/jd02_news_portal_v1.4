package com.edu.news_portal.db_creator;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CreateDB {
	
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// ВАЖНО: Сначала создайте базу данных вручную или через SQL скрипт
		// Используйте: CREATE DATABASE jd2_news_portal;
		Connection connection = DriverManager.getConnection(
			"jdbc:mysql://localhost:3306/jd2_news_portal?useSSL=false&serverTimezone=UTC", 
			"root", 
			"1234"
		);
		
		String sql_insert_roles = "INSERT INTO roles (name) VALUE (?)";
		String sql_insert_user_status = "INSERT INTO user_status (user_status) VALUE (?)";
		String sql_insert_news_status = "INSERT INTO news_status (title) VALUE (?)";
		
		PreparedStatement ps = connection.prepareStatement(sql_insert_roles);
		PreparedStatement ps1 = connection.prepareStatement(sql_insert_user_status);
		PreparedStatement ps2 = connection.prepareStatement(sql_insert_news_status);
		
		
		// Вставка ролей (игнорируем дубликаты)
		try {
			ps.setString(1, "user");
			ps.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Роль 'user' уже существует или ошибка: " + e.getMessage());
		}
		
		try {
			ps.setString(1, "reporter");
			ps.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Роль 'reporter' уже существует или ошибка: " + e.getMessage());
		}
		
		try {
			ps.setString(1, "moderator");
			ps.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Роль 'moderator' уже существует или ошибка: " + e.getMessage());
		}
		
		try {
			ps.setString(1, "admin");
			ps.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Роль 'admin' уже существует или ошибка: " + e.getMessage());
		}
		
		try {
			ps.setString(1, "super_admin");
			ps.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Роль 'super_admin' уже существует или ошибка: " + e.getMessage());
		}
		
		// Вставка статусов пользователей
		try {
			ps1.setString(1, "active");
			ps1.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Статус 'active' уже существует или ошибка: " + e.getMessage());
		}
		
		try {
			ps1.setString(1, "blocked");
			ps1.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Статус 'blocked' уже существует или ошибка: " + e.getMessage());
		}
		
		// Вставка статусов новостей
		try {
			ps2.setString(1, "published");
			ps2.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Статус новости 'published' уже существует или ошибка: " + e.getMessage());
		}

		try {
			ps2.setString(1, "draft");
			ps2.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Статус новости 'draft' уже существует или ошибка: " + e.getMessage());
		}

		try {
			ps2.setString(1, "archived");
			ps2.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Статус новости 'archived' уже существует или ошибка: " + e.getMessage());
		}
		
		ps.close();
		ps1.close();
		ps2.close();
		connection.close();
		
		System.out.println("Справочные данные успешно добавлены!");
	}

}

