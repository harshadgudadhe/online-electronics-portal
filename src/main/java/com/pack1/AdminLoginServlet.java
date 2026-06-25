package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		AdminBean abean = new AdminLoginDAO().checkAdminLogin(req.getParameter("a_name"), req.getParameter("a_pass"));
		
		if(abean==null)
		{
			req.setAttribute("MSG", "Invalid Login Credentials!!!");
			req.getRequestDispatcher("adminLogin.html").forward(req, resp);
		}else 
		{
		     HttpSession session = req.getSession();
		     session.setAttribute("abean", abean);
		     req.getRequestDispatcher("AdminHome.jsp").forward(req, resp);
		}
	}
}