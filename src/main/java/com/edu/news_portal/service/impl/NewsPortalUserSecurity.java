package com.edu.news_portal.service.impl;

import java.util.Optional;

import com.edu.news_portal.dao.DaoException;
import com.edu.news_portal.dao.DaoProvider;
import com.edu.news_portal.dao.UserDao;
import com.edu.news_portal.dao.util.UserReferenceData;
import com.edu.news_portal.beans.RegistrationInfo;
import com.edu.news_portal.beans.User;
import com.edu.news_portal.service.ServiceException;
import com.edu.news_portal.service.UserSecurity;
import com.edu.news_portal.util.RegistrationValidator;

public class NewsPortalUserSecurity implements UserSecurity {

	private final UserDao userDao = DaoProvider.getInstance().getUserDao();

	@Override
	public Optional<User> signIn(String email, String password) throws ServiceException {

		if (email == null || password == null || email.isBlank() || password.isBlank()) {
			throw new ServiceException("Email и пароль не могут быть пустыми");
		}

		try {
			Optional<User> maybeUser = userDao.checkControl(email, password);

			User user = maybeUser.orElseThrow(() -> new ServiceException("Пользователь не найден"));

			
			if (user.getStatusId() == UserReferenceData.USER_STATUS_BLOCKED_ID) {
				throw new ServiceException("Пользователь заблокирован");
			}

			return Optional.of(user);

		} catch (DaoException e) {
			throw new ServiceException("Ошибка при входе пользователя", e);
		}
	}

	@Override
	public boolean signUp(RegistrationInfo regInfo) throws ServiceException {

		try {
			if (!RegistrationValidator.isValid(regInfo)) {
				System.out.println("Email valid: " + RegistrationValidator.isValidEmail(regInfo.getEmail()));
				System.out.println("Password valid: " + RegistrationValidator.isValidPassword(regInfo.getPassword()));
				System.out.println("Name valid: " + RegistrationValidator.isValidName(regInfo.getName()));
				System.out.println("Surname valid: " + RegistrationValidator.isValidSurname(regInfo.getSurname()));
				throw new ServiceException("Некорректные данные при регистрации. Проверьте формат email, пароль (минимум 6 символов, буквы и цифры), имя и фамилию (с заглавной буквы)");
			}

			// Проверяем, что пользователь с таким email уже не существует
			Optional<User> existingUser = userDao.findByEmail(regInfo.getEmail());
			if (existingUser.isPresent()) {
				throw new ServiceException("Пользователь с таким email уже существует");
			}

			return userDao.registration(regInfo);

		} catch (DaoException e) {
			throw new ServiceException("Ошибка при регистрации: " + e.getMessage(), e);
		}
	}
	
	@Override
	public Optional<User> findByEmail(String email) throws ServiceException {
	    if (email == null || email.isBlank()) {
	        return Optional.empty();
	    }
	    try {
	        return userDao.findByEmail(email); 
	    } catch (DaoException e) {
	        throw new ServiceException("Ошибка при поиске пользователя по email", e);
	    }
	}

}

