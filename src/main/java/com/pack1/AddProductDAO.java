package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddProductDAO 
{
   public int insertProduct(ProductBean pb) throws Exception
   {
	   int rowCount=0;
	   try 
	   {
		   Connection con = DBConnect.getCon();
		   PreparedStatement ps = con.prepareStatement("INSERT INTO PRODUCT VALUES(?,?,?,?,?)");
		   ps.setString(1, pb.getP_Code());
		   ps.setString(2, pb.getP_Name());
		   ps.setString(3, pb.getP_Company());
		   ps.setString(4, pb.getP_Price());
		   ps.setString(5, pb.getP_Qty());
		   rowCount = ps.executeUpdate();
		   
	   }catch(Exception e) 
	   {
		   //e.printStackTrace();
		   throw e;                  //Throwing exception to caller class to handle
	   }
	   
	   return rowCount;
   }
}