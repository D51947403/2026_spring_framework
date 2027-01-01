package com.mainaha.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mainaha.autowire.BoatDemo;
import com.mainaha.autowire.EngineDemo;

@Configuration
public class EngineConfig {

	@Bean("carEngineBean")
	public EngineDemo carEngineBean() {
		EngineDemo engineObj = new EngineDemo();
		engineObj.setEngineType("2-Stroke 1200CC");
		return engineObj;
	}
	
	@Bean("bikeEngineBean")
	public EngineDemo bikeEngineBean() {
		EngineDemo engineObj = new EngineDemo();
		engineObj.setEngineType("4-Stroke 125CC");
		return engineObj;
	}
	
	@Bean("boatEngineBean")
	public EngineDemo boatEngineBean() {
		EngineDemo engineObj = new EngineDemo();
		engineObj.setEngineType("4-Stroke 400CC");
		return engineObj;
	}
}
