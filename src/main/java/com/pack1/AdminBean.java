package com.pack1;

import java.io.Serializable;

public class AdminBean implements Serializable
{
   private String a_name;
   private String a_password;
   private String a_fname;
   private String a_lname;
   private String a_address;
   private String a_mailId;
   private String a_phoneNo;
   
   public AdminBean()
   {
	   
   }

   public String getA_name() {
	return a_name;
   }

   public void setA_name(String a_name) {
	this.a_name = a_name;
   }

   public String getA_password() {
	return a_password;
   }

   public void setA_password(String a_password) {
	this.a_password = a_password;
   }

   public String getA_fname() {
	return a_fname;
   }

   public void setA_fname(String a_fname) {
	this.a_fname = a_fname;
   }

   public String getA_lname() {
	return a_lname;
   }

   public void setA_lname(String a_lname) {
	this.a_lname = a_lname;
   }

   public String getA_address() {
	return a_address;
   }

   public void setA_address(String a_address) {
	this.a_address = a_address;
   }

   public String getA_mailId() {
	return a_mailId;
   }

   public void setA_mailId(String a_mailId) {
	this.a_mailId = a_mailId;
   }

   public String getA_phoneNo() {
	return a_phoneNo;
   }

   public void setA_phoneNo(String a_phoneNo) {
	this.a_phoneNo = a_phoneNo;
   }
   
   
}