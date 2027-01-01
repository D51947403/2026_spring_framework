package com.constructor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.constructor.injection.Answer;

@Configuration
public class AnswerConfig {
 
	@Bean
	@Primary
	public Answer answerBean1() {
		
		return new Answer(10,"Java is Plateform independent", "Devendra");
		
	}
	
	@Bean
	public Answer answerBean2() {
		
		return new Answer(20,"Java is Object Oriented", "Harish");
	}
	
	@Bean
	public Answer answerBean3() {
		
		return new Answer(30,"Java is secure", "Tomar");
	}
}
