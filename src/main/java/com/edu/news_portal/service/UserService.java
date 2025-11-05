package com.edu.news_portal.service;

import java.util.Optional;

import com.edu.news_portal.beans.RegistrationInfo;
import com.edu.news_portal.beans.User;

public interface UserService {
	Optional<User> checkControl(String email, String password) throws ServiceException;
	Optional<User> findByEmail(String email) throws ServiceException;
	boolean registration(RegistrationInfo regInfo) throws ServiceException;
}

