package com.constructor.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.constructor.injection.Address;

@Configuration
@Import({
	EmployeeConfig.class,
	CustomerConfig.class,
	QuestionConfig.class,
	AnswerConfig.class,
	QuestionDemoConfig.class
})
public class AppConfig {
	
	@Bean
	public Address addressBean() {
		return new Address("Satna", "M.P.", "India");
	}
}
