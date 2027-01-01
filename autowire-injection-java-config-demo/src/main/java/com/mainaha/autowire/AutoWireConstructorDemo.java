package com.mainaha.autowire;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mainaha.config.AppConfig;

public class AutoWireConstructorDemo {

	public static void main(String[] args) {
		System.out.println("Autowire injection with constructor using Java Configuration");
		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class) ){

			BoatDemo boatObj= context.getBean("boatBean", BoatDemo.class);
			
			boatObj.printBoat();
			
			EngineDemo engineObj= boatObj.engineDemo;
			
			engineObj.printEngine();
			
			System.out.println(engineObj.getEngineType());
			
			
		}
	}

}
