package com.mainaha.autowire;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mainaha.config.AppConfig;

public class AutoWireByNameDemo {

	public static void main(String[] args) {
		System.out.println("Autowire injection by name using Java Configuration");
		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class) ){

			CarDemo carObj= context.getBean("carBean", CarDemo.class);
			
			carObj.display();
			
			carObj.printCar();
			
			EngineDemo engineObj= carObj.getEngineBean();
			
			engineObj.printEngine();
		}
	}

}
