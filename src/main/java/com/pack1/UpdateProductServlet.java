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

@WebServlet("/update")
public class UpdateProductServlet extends HttpServlet
{
    private String parameter;

	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
    	HttpSession session = req.getSession(false);
        
        
        if(session == null)
        {
       	 throw new RuntimeException("Session Expired!!!");
        }else 
        {
        	String pprice = req.getParameter("pprice");
        	String ppqty = req.getParameter("pqty");
        	String pcode = req.getParameter("pcode");
        	
        	ArrayList<ProductBean> pList = (ArrayList<ProductBean>)session.getAttribute("pList");
        	Iterator<ProductBean> itr = pList.iterator();
        	ProductBean pb = null;
        	while(itr.hasNext())
        	{
        		pb = itr.next();
        		if(pcode.equals(pb.getP_Code()))
        		{
        			break;
        		}	
        	}
        	pb.setP_Price(pprice);
        	pb.setP_Qty(ppqty);
        	
        	
        	int rowCount = new UpdateProductDAO().updateProduct(pb);
        	
        	if(rowCount>0)
        	{
        		req.setAttribute("MSG", "Product Inventory Updated!!!");
        		req.getRequestDispatcher("UpdateProduct.jsp").forward(req, resp);
        	}else 
        	{
        		req.setAttribute("MSG", "Product Inventory Updatation Failed!!!");
        		req.getRequestDispatcher("UpdateProduct.jsp").forward(req, resp);
        	}
        }
        
    }
}
