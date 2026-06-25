package com.pack1;

import java.io.Serializable;

public class CustomerBean implements Serializable
{
	   private String c_name;
	   private String c_password;
	   private String c_fname;
	   private String c_lname;
	   private String c_address;
	   private String c_mailId;
	   private String c_phoneNo;
	   
	   public CustomerBean()
	   {
		   
	   }

	   public String getC_name() {
		   return c_name;
	   }

	   public void setC_name(String c_name) {
		   this.c_name = c_name;
	   }

	   public String getC_password() {
		   return c_password;
	   }

	   public void setC_password(String c_password) {
		   this.c_password = c_password;
	   }

	   public String getC_fname() {
		   return c_fname;
	   }

	   public void setC_fname(String c_fname) {
		   this.c_fname = c_fname;
	   }

	   public String getC_lname() {
		   return c_lname;
	   }

	   public void setC_lname(String c_lname) {
		   this.c_lname = c_lname;
	   }

	   public String getC_address() {
		   return c_address;
	   }

	   public void setC_address(String c_address) {
		   this.c_address = c_address;
	   }

	   public String getC_mailId() {
		   return c_mailId;
	   }

	   public void setC_mailId(String c_mailId) {
		   this.c_mailId = c_mailId;
	   }

	   public String getC_phoneNo() {
		   return c_phoneNo;
	   }

	   public void setC_phoneNo(String c_phoneNo) {
		   this.c_phoneNo = c_phoneNo;
	   }


}