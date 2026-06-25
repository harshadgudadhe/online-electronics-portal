package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginDAO 
{
   public AdminBean checkAdminLogin(String aname, String apwd )
   {
	   AdminBean ab = null;
	   try 
	   {
		  Connection con = DBConnect.getCon();
		  PreparedStatement ps = con.prepareStatement("SELECT*FROM ADMIN WHERE uname=? AND PWORD=?");
		  ps.setString(1, aname);
		  ps.setString(2, apwd);
		  ResultSet rs = ps.executeQuery();
		  
		  
		  if(rs.next())
		  {
			  ab = new AdminBean();
			  ab.setA_name(rs.getString(1));
			  ab.setA_password(rs.getString(2));
			  ab.setA_fname(rs.getString(3));
			  ab.setA_lname(rs.getString(4));
			  ab.setA_address(rs.getString(5));
			  ab.setA_mailId(rs.getString(6));
			  ab.setA_phoneNo(rs.getString(7));
		  }
	   }catch(Exception e)
	   {
		   e.printStackTrace();
	   }
	   
	   return ab;
   }
}