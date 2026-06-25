package com.pack1;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/view")
public class ViewProductServlet extends HttpServlet 
{
   @Override
   protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
   {
	   HttpSession session = req.getSession(false);
	   
	   if(session==null)
	   {
		   throw new RuntimeException("Session Expired!!!");
	   }else 
	   {
		   ArrayList<ProductBean> pList = new ViewProductDAO().viewProducts();
		   session.setAttribute("pList", pList);
		   req.getRequestDispatcher("ViewProduct.jsp").forward(req, resp);
	   }
   }
}