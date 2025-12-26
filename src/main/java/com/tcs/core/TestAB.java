package com.tcs.core;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
public class TestAB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*B b=new B();
		System.out.println(b.useMethod());*/
		
		//botstrap IOC Container
		
		/*ClassPathXmlApplicationContext  context = new ClassPathXmlApplicationContext("Beans.xml");

		if(context.containsBean("a")) {
			A a = (A) context.getBean("a");
			System.out.println(a.method());
		}
		
		if(context.containsBean("b")) {
			B b = (B) context.getBean("b");
			System.out.println(b.useMethod());
		}*/
		
		
		BeanFactory context = new  FileSystemXmlApplicationContext("Beans.xml");
		if(context.containsBean("a")) {
			A a = (A) context.getBean("a");
			System.out.println(a.method());
		}
		
		if(context.containsBean("b")) {
			B b = (B) context.getBean("b");
			System.out.println(b.useMethod());
		}
	}

}
