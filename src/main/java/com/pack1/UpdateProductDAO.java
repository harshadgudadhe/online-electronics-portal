package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProductDAO 
{
   public int updateProduct(ProductBean pb)
   {
	   int rowCount = 0;
	   try 
	   {
		   Connection con = DBConnect.getCon();
		   PreparedStatement ps = con.prepareStatement("UPDATE PRODUCT SET PPRICE=?, PQTY=? WHERE PCODE=?");
		   ps.setString(1, pb.getP_Price());
		   ps.setString(2, pb.getP_Qty());
		   ps.setString(3, pb.getP_Code());
		   rowCount = ps.executeUpdate();
	   }catch(Exception e)
	   {
		   e.printStackTrace();
	   }
	   
	   return rowCount;
   }
}