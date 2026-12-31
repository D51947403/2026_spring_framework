package com.mainaha.autowire;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutoWireByTypeDemo {

	public static void main(String[] args) {
		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("springContext.xml")) {

			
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
