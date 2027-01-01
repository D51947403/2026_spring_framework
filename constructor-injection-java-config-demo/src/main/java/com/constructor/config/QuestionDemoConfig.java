package com.constructor.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

import com.constructor.injection.Answer;
import com.constructor.injection.QuestionDemo;

@Configuration
// Here import statement is optional
@Import(AnswerConfig.class)
public class QuestionDemoConfig {

	// 1st approach
	@Bean
	@Primary
	public QuestionDemo questionDemoBean(List<Answer> answerList) {

		return new QuestionDemo(123, "What is Java?", answerList);
	}

	// 2nd approach
	@Bean
	public QuestionDemo questionDemoBeanQualifier(@Qualifier("answerBean1") Answer answer1,
			@Qualifier("answerBean3") Answer answer3) {
		List<Answer> answerList = List.of(answer1, answer3);
		return new QuestionDemo(123, "What is Java?", answerList);
	}
}
