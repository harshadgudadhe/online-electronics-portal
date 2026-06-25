package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/aps")
public class AddProductServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		   try {
			   HttpSession session = req.getSession(false);
			   
			   if(session==null)
			   {
				   throw new  RuntimeException("Session Expired!!");
			   }else
			   {
				   ProductBean pb = new ProductBean();
				   pb.setP_Code(req.getParameter("pcode"));
				   pb.setP_Name(req.getParameter("pname"));
				   pb.setP_Company(req.getParameter("pcompany"));
				   pb.setP_Price(req.getParameter("pprice"));
				   pb.setP_Qty(req.getParameter("pqty"));
				   int rowCount = new AddProductDAO().insertProduct(pb); 
				   if(rowCount>0) 
				   {
					   req.setAttribute("MSG", "Product inserted Successfully!!!");
					   req.getRequestDispatcher("AddProduct.jsp").forward(req, resp);
				   }
				   //else 
//				   {
//					   throw new RuntimeException("Product insertion Failed!!!");
//				   }
			   }
		   }catch(Exception e) 
		   {
			   req.setAttribute("msg", "Duplicate productID's not allowed");
			   req.getRequestDispatcher("Error.jsp").forward(req, resp);;
		   }
		   
	}
}
