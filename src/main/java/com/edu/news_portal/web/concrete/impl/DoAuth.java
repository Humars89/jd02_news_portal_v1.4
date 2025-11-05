package com.edu.news_portal.web.concrete.impl;

import java.io.IOException;
import java.util.Optional;

import com.edu.news_portal.beans.User;
import com.edu.news_portal.service.ServiceException;
import com.edu.news_portal.service.ServiceProvider;
import com.edu.news_portal.service.UserSecurity;
import com.edu.news_portal.web.concrete.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DoAuth implements Command {

	private final UserSecurity security = ServiceProvider.getInstance().getUserSecurity();

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try {
			Optional<User> maybeUser = security.signIn(email, password);
			
			if (maybeUser.isEmpty()) {
                response.sendRedirect("NewsPortalController?command=page_auth&authError=true");
                return;
            }
			
			User user = maybeUser.get();

			HttpSession session = request.getSession(true);
			session.setAttribute("auth", user);
			
			String rememberMe = request.getParameter("remember-me");
			if (rememberMe != null) {
				Cookie cookie = new Cookie("remember-me", user.getEmail()); // используем email!
				cookie.setMaxAge(60 * 60 * 24 * 30); // срок жизни 30 дней 
				cookie.setPath("/"); // доступ к Cookie во всем приложении
				response.addCookie(cookie);
				System.out.println("[DoAuth] Cookie set: " + cookie.getName() + " = " + cookie.getValue());
			}

			// Проверяем, есть ли редирект на другую страницу
			String redirect = request.getParameter("redirect");
			String redirectId = request.getParameter("id");
			if (redirect != null && !redirect.isEmpty()) {
				String redirectUrl = "NewsPortalController?command=" + redirect;
				if (redirectId != null && !redirectId.isEmpty()) {
					redirectUrl += "&id=" + redirectId;
				}
				response.sendRedirect(redirectUrl);
			} else {
				response.sendRedirect("NewsPortalController?command=page_user_home");
			}

		} catch (ServiceException ex) {
			ex.printStackTrace(); // Для отладки
			request.setAttribute("error", "Ошибка при входе: " + ex.getMessage());
			try {
				request.getRequestDispatcher("WEB-INF/jsp/auth.jsp").forward(request, response);
			} catch (Exception e) {
				response.sendRedirect(request.getContextPath() + "/error.jsp");
			}
		} catch (Exception ex) {
			ex.printStackTrace(); // Для отладки
			request.setAttribute("error", "Непредвиденная ошибка: " + ex.getMessage());
			try {
				request.getRequestDispatcher("WEB-INF/jsp/auth.jsp").forward(request, response);
			} catch (Exception e) {
				response.sendRedirect(request.getContextPath() + "/error.jsp");
			}
		}

	}

}

