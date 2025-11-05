package com.edu.news_portal.web.concrete.impl;

import java.io.IOException;

import com.edu.news_portal.beans.RegistrationInfo;
import com.edu.news_portal.service.ServiceException;
import com.edu.news_portal.service.ServiceProvider;
import com.edu.news_portal.service.UserSecurity;
import com.edu.news_portal.web.concrete.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DoRegistration implements Command {
	
	private final UserSecurity userSecurity = ServiceProvider.getInstance().getUserSecurity();

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
				
		RegistrationInfo.RegBuider builder = new RegistrationInfo.RegBuider();
		
		builder.setEmail(request.getParameter("email")).setPassword(request.getParameter("password")).setName(request.getParameter("name")).setSurname(request.getParameter("surname"));
		
		RegistrationInfo regInfo = builder.build();
		
		try {
			
			// Проверяем, что все поля заполнены
			if (regInfo.getEmail() == null || regInfo.getEmail().isEmpty() ||
			    regInfo.getPassword() == null || regInfo.getPassword().isEmpty() ||
			    regInfo.getName() == null || regInfo.getName().isEmpty() ||
			    regInfo.getSurname() == null || regInfo.getSurname().isEmpty()) {
				response.sendRedirect("NewsPortalController?command=page_registration&registerError=true");
				return;
			}
			
			userSecurity.signUp(regInfo);
			response.sendRedirect("NewsPortalController?command=page_auth&after_reg=true");
			
		} catch(ServiceException e) {
			e.printStackTrace(); // Для отладки
			response.sendRedirect("NewsPortalController?command=page_registration&registerError=true");
		}
		
	}

}

