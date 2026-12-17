package com.xmldemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class StudentDemo {

	public static void main(String[] args) {
		@SuppressWarnings("resource")
		// Create Spring IoC Container
		ApplicationContext appCon=new ClassPathXmlApplicationContext("SpringContext.xml"); 
		 // Get Bean from Spring Container
		StudentBean factory=(StudentBean)appCon.getBean("studentbean"); 
		
		factory.displayInfo(); 
		
	}

}
