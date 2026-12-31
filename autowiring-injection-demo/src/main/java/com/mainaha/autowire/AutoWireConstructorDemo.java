package com.mainaha.autowire;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutoWireConstructorDemo {

	public static void main(String[] args) {
		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("springConfig.xml")) {

			
			BoatDemo boatObj= context.getBean("boatBean", BoatDemo.class);
			
			boatObj.printBoat();
			
			EngineDemo engineObj= boatObj.engineDemo;
			
			engineObj.printEngine();
			
			System.out.println(engineObj.getEngineType());
			
			
		}
	}

}
