package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BuyProductDAO 
{
   ProductBean pb = null;
   
   public ProductBean buyProduct(String pcode)
   {
	   
	   try 
	   {
		   Connection con = DBConnect.getCon();
		   PreparedStatement ps = con.prepareStatement("SELECT*FROM PRODUCT WHERE PCODE=?");
		   ps.setString(1, pcode);
		   ResultSet rs = ps.executeQuery();
		   if(rs.next())
		   {
			   pb = new ProductBean();
			   pb.setP_Code(rs.getString(1));
			   pb.setP_Name(rs.getString(2));
			   pb.setP_Company(rs.getString(3));
			   pb.setP_Price(rs.getString(4));
			   pb.setP_Qty(rs.getString(5));
		   }
	   }catch(Exception e)
	   {
		   
	   }
	   
	   return pb;
   }
}