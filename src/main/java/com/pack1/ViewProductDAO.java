package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewProductDAO 
{
   ArrayList<ProductBean> plist = new ArrayList<ProductBean>(); 
   
   public ArrayList<ProductBean> viewProducts()
   {
	  ProductBean pb = null;
	  try 
	  {
		  Connection con = DBConnect.getCon();
		  PreparedStatement ps = con.prepareStatement("SELECT * FROM PRODUCT");
		  ResultSet rs = ps.executeQuery();
		  
		  while(rs.next())
		  {
			pb = new ProductBean();
			pb.setP_Code(rs.getString(1));
			pb.setP_Name(rs.getString(2));
			pb.setP_Company(rs.getString(3));
			pb.setP_Price(rs.getString(4));
			pb.setP_Qty(rs.getString(5));
			plist.add(pb);
		  }
		  
	  }catch(Exception e) 
	  {
		  e.printStackTrace();
	  }   
	  
	  return plist;
   }
}