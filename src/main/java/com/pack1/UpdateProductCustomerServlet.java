package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/updateProduct")
public class UpdateProductCustomerServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);
		
		if(session==null) {
			
			res.sendRedirect("ViewProduct1.jsp");
			return;
		}
		else {
			
			String p_code =req.getParameter("pcode");
			int qty=Integer.parseInt(req.getParameter("rqty"));
			int  price =Integer.parseInt(req.getParameter("pprice"));
			
			
			int rowCount = new UpdateProductCustomerDAO().updateProduct(p_code,qty);
			
			if(rowCount>0)
			{    
				int total=price*qty;
				
				session.setAttribute("total", total);
				session.setAttribute("msg","Your order is Placed Successfully");
				req.getRequestDispatcher("OrderConfirmed.jsp").forward(req, res);
				
			}
			else
			{
				res.getWriter().println("<h1 >Product Not Available</h1>");
			}
		}
	}

}
