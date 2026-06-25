package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect 
{
    static Connection con = null;
    
    static 
    {
    	try 
    	{
    	  Class.forName(DBInfo.driver);
    	  con = DriverManager.getConnection(DBInfo.url, DBInfo.uname, DBInfo.upass);
    	}catch(Exception e)
    	{
    		System.out.println("Exception occured in DBConnect class");
    		e.printStackTrace();
    	}
    }
    
    public static Connection getCon() 
    {
    	return con;
    } 
}