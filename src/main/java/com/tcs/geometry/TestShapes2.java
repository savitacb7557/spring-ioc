package com.tcs.geometry;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestShapes2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		  
		  //Object bean = context.getBean("util");
		  boolean result = context.isSingleton("util");
		  System.out.println(result);
		  
		  
		  Mesuration2 m = (Mesuration2) context.getBean("util");
		  
		  System.out.println(m.callArea());
		  System.out.println(m.callPerimeter());
		  

	}

}
//default scope is singleton means only one bean instance is created for Object but will have multiple references
//there for entire project(every servlet is singleton in java)