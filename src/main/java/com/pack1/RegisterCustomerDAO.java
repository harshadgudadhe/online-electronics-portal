package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterCustomerDAO 
{
   public int registerCustomer(CustomerBean cb)
   {
	   int rowCount = 0;
	   try 
	   {
		   Connection con = DBConnect.getCon();
		   PreparedStatement ps = con.prepareStatement("INSERT INTO CUSTOMER VALUES(?,?,?,?,?,?,?)");
		   ps.setString(1, cb.getC_name());
		   ps.setString(2, cb.getC_password());
		   ps.setString(3, cb.getC_fname());
		   ps.setString(4, cb.getC_lname());
		   ps.setString(5, cb.getC_address());
		   ps.setString(6, cb.getC_mailId());
		   ps.setString(7, cb.getC_phoneNo());
		   rowCount = ps.executeUpdate();
		   
	   }catch(Exception e)
	   {
		   e.printStackTrace();
	   }
	   
	   return rowCount;
   }
}