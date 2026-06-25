package com.pack1;

import javax.servlet.ServletRequestAttributeEvent;
import javax.servlet.ServletRequestAttributeListener;
import javax.servlet.ServletRequestEvent;
import javax.servlet.annotation.WebListener;

@WebListener
public class ServletRequestListener implements javax.servlet.ServletRequestListener,  ServletRequestAttributeListener
{
   @Override
   public void requestInitialized(ServletRequestEvent sre) 
   {
	  System.out.println("ServletRequest Object Initialized");
	  
   }
   
   @Override
   public void requestDestroyed(ServletRequestEvent sre) 
   {
     System.out.println("ServletRequest Object destroyed");
   }
   
   @Override
   public void attributeAdded(ServletRequestAttributeEvent srae) 
   {
      System.out.println("Attribute added to ServletRequest: "+srae.getName());
   }
   
   @Override
   public void attributeRemoved(ServletRequestAttributeEvent srae) 
   {
        System.out.println("Attribute removed from ServletRequest: "+srae.getName());
   }   
}