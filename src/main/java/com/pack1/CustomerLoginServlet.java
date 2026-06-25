package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/customerLogin")
public class CustomerLoginServlet extends HttpServlet 
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		CustomerBean cbean = new CustomerLoginDAO().checkCustomerLogin(req.getParameter("c_name"), req.getParameter("c_pass"));
		
		if(cbean==null)
		{
			req.setAttribute("MSG", "Invalid Login Credentials!!!");
			req.getRequestDispatcher("customerLogin.html").forward(req, resp);
		}else 
		{
		     HttpSession session = req.getSession();
		     session.setAttribute("cbean", cbean);
		     req.getRequestDispatcher("CustomerHome.jsp").forward(req, resp);
		}
	}
}