package com.mainaha.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.mainaha.autowire.BikeDemo;
import com.mainaha.autowire.BoatDemo;
import com.mainaha.autowire.CarDemo;
import com.mainaha.autowire.EngineDemo;

@Configuration
@Import({ EngineConfig.class, MeterConfig.class })
public class AppConfig {
	@Bean
	public CarDemo carBean() {
		CarDemo carObj = new CarDemo();
		carObj.setCarModel("Nexon");
		carObj.setColor("Blue");
		return carObj;

	}

	@Bean
	public BikeDemo bikeBean() {
		BikeDemo bikeObj = new BikeDemo();
		bikeObj.setBikeModel("Bajaj Pulsar");
		bikeObj.setPrice(12000);
		return bikeObj;

	}

	@Bean
	public BoatDemo boatBean(@Qualifier("boatEngineBean") EngineDemo engine) {
		BoatDemo boatObj = new BoatDemo("Simple Boat", engine);
		return boatObj;
	}

}
