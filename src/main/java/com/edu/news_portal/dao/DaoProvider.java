package com.edu.news_portal.dao;

import com.edu.news_portal.dao.impl.NewsDaoImpl;
import com.edu.news_portal.dao.impl.UserDaoImpl;

public final class DaoProvider {

	private static final DaoProvider instance = new DaoProvider();

	private final NewsDao newsDao = new NewsDaoImpl();
	private final UserDao userDao = new UserDaoImpl();

	private DaoProvider() {
		
	}

	public NewsDao getNewsDao() {
		return newsDao;
	}

	public UserDao getUserDao() {
		return userDao;
	}

	public static DaoProvider getInstance() {
		return instance;
	}

}

