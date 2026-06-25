package com.pack1;

import java.io.Serializable;

public class ProductBean  implements Serializable
{
	private String p_Code;
   private String p_Name;
   private String p_Company;
   private String p_Price;
   private String p_Qty;
   
   public ProductBean() {}

   public String getP_Code() {
	return p_Code;
   }

   public void setP_Code(String p_Code) {
	this.p_Code = p_Code;
   }

   public String getP_Name() {
	return p_Name;
   }

   public void setP_Name(String p_Name) {
	this.p_Name = p_Name;
   }

   public String getP_Company() {
	return p_Company;
   }

   public void setP_Company(String p_Company) {
	this.p_Company = p_Company;
   }

   public String getP_Price() {
	return p_Price;
   }

   public void setP_Price(String p_Price) {
	this.p_Price = p_Price;
   }

   public String getP_Qty() {
	return p_Qty;
   }

   public void setP_Qty(String p_Qty) {
	this.p_Qty = p_Qty;
   }
   
   
   
}
