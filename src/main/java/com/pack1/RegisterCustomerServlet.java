package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/customerRegister")
public class RegisterCustomerServlet extends HttpServlet
{
   @Override
   protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
   {
	   String username = req.getParameter("c_name");
	   String pass = req.getParameter("c_pass");
	   String fname = req.getParameter("c_fname");
	   String lname = req.getParameter("c_lname");
	   String address = req.getParameter("c_addr");
	   String  mailID= req.getParameter("c_mail");
	   String  phoneNo= req.getParameter("c_mobile");
	   
	   CustomerBean cb = new CustomerBean();
	   cb.setC_name(username);
	   cb.setC_password(pass);
	   cb.setC_fname(fname);
	   cb.setC_lname(lname);
	   cb.setC_address(address);
	   cb.setC_mailId(mailID);
	   cb.setC_phoneNo(phoneNo);
	   
	   RegisterCustomerDAO rcd = new RegisterCustomerDAO();
	   int rowCount = rcd.registerCustomer(cb);
	   
	   
	   if(rowCount>0)
	   {
		   req.setAttribute("MSG", "User Register Succesfully!!!");
		   req.getRequestDispatcher("customerLogin.html").include(req, resp);
	   }else 
	   {
		   req.setAttribute("MSG", "New User Registration Failed!!!");
		   req.getRequestDispatcher("index.html").include(req, resp);
	   }
   }
}