package com.edu.news_portal.dao;

import com.edu.news_portal.beans.RegistrationInfo;
import com.edu.news_portal.beans.User;
import java.util.Optional;

public interface UserDao {
    Optional<User> checkControl(String email, String password) throws DaoException;
    Optional<User> findByEmail(String email) throws DaoException;
    boolean registration(RegistrationInfo regInfo) throws DaoException;
}
