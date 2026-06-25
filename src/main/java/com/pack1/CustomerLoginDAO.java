package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLoginDAO 
{
	public CustomerBean checkCustomerLogin(String cname, String cpwd )
	   {
		CustomerBean cb = null;
		   try 
		   {
			  Connection con = DBConnect.getCon();
			  PreparedStatement ps = con.prepareStatement("SELECT*FROM CUSTOMER WHERE uname=? AND PWORD=?");
			  ps.setString(1, cname);
			  ps.setString(2, cpwd);
			  ResultSet rs = ps.executeQuery();
			  
			  
			  if(rs.next())
			  {
				  cb = new CustomerBean();
				  cb.setC_name(rs.getString(1));
				  cb.setC_password(rs.getString(2));
				  cb.setC_fname(rs.getString(3));
				  cb.setC_lname(rs.getString(4));
				  cb.setC_address(rs.getString(5));
				  cb.setC_mailId(rs.getString(6));
				  cb.setC_phoneNo(rs.getString(7));
			  }
		   }catch(Exception e)
		   {
			   e.printStackTrace();
		   }
		   
		   return cb;
	   }
}