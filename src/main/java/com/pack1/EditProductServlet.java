package com.pack1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/edit")
public class EditProductServlet extends HttpServlet
{
       @Override
       protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
       {
             HttpSession session = req.getSession(false);
             
             
             if(session == null)
             {
            	 throw new RuntimeException("Session Expired!!!");
             }else 
             {
            	 String pcode = req.getParameter("pcode");
                 ArrayList<ProductBean> products = (ArrayList<ProductBean>)session.getAttribute("pList");
                 Iterator<ProductBean> itr = products.iterator();
                 ProductBean pb=null;
                 while(itr.hasNext())
                 {
                	 pb = itr.next();
                	 if(pcode.equals(pb.getP_Code()))
                	 {
                		 break;
                	 }
                 }
                 req.setAttribute("pbean", pb);
                 req.getRequestDispatcher("EditProduct.jsp").forward(req, resp);
             }
       }
}
