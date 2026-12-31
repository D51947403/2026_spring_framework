package com.mainaha.autowire;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutoWireByNameDemo {

	public static void main(String[] args) {
		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {

			
			CarDemo carObj= context.getBean("carBean", CarDemo.class);
			
			carObj.display();
			
			carObj.printCar();
			
			EngineDemo engineObj= carObj.getEngineBean();
			
			engineObj.printEngine();
		}
	}

}
