package com.constructor.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.constructor.injection.Question;

@Configuration
public class QuestionConfig {

	@Bean
	@Primary
	public Question questionBeanDefault() {

		return new Question();
	}

	@Bean
	public Question questionBeanList() {
		List<String> answerList = List.of("Capital is money.", "Capital is the center place of any state or country.",
				"Block letter is called Capital");

		return new Question(222, "What is Capital?", answerList);
	}
}
