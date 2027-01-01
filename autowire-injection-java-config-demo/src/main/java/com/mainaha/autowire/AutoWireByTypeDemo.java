package com.mainaha.autowire;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mainaha.config.AppConfig;

public class AutoWireByTypeDemo {

	public static void main(String[] args) {
		System.out.println("Autowire injection by type using Java Configuration");
		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class) ){

			BikeDemo bikeObj= context.getBean("bikeBean", BikeDemo.class);
			
			bikeObj.display();
			
			EngineDemo engineObj= bikeObj.getEngineObj();
			
			engineObj.printEngine();
			System.out.println(engineObj.getEngineType());
			
			MeterDemo meterObj= bikeObj.getMeterObj();
			
			meterObj.printMeter();
			System.out.println(meterObj.getMeterName());
		}
	}

}
