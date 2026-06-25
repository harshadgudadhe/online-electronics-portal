package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/buy")
public class BuyProductServlet extends HttpServlet 
{
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
  {
	  HttpSession session = req.getSession(false);
	  String pcode = req.getParameter("pcode");
	  if(session==null)
	  {
		  throw new RuntimeException("Session Expired!!!");
	  }else 
	  {
		  ProductBean pb = new BuyProductDAO().buyProduct(pcode);
		  req.setAttribute("product", pb);
		  req.getRequestDispatcher("BuyProduct.jsp").forward(req, resp);
	  }  
  }
}
