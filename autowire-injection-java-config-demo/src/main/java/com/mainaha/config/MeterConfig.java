package com.mainaha.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mainaha.autowire.MeterDemo;

@Configuration
public class MeterConfig {

	@Bean("meterBean")
	public MeterDemo meterBean() {
		MeterDemo meterObj= new MeterDemo();
		meterObj.setMeterName("Digital meter");
		return meterObj;
	}
}
