package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProductCustomerDAO 
{
     public int updateProduct(String pcode,int  reqQuantity) 
     {
		int rowCount=0;
	
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pt = con.prepareStatement("update product set pqty=pqty-? where pcode=? And pqty>=?");
			pt.setInt(1,reqQuantity );
			pt.setString(2, pcode);
			pt.setInt(3,reqQuantity );
			rowCount = pt.executeUpdate();
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}