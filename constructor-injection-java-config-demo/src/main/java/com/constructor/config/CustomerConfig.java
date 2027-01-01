package com.constructor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.constructor.injection.Customer;

@Configuration
public class CustomerConfig {
	@Bean
	@Primary
	public Customer customerBean1() {
		return new Customer("Mahesh", 35);
	}
	
	@Bean
	public Customer customerBean2() {
		return new Customer("Rajesh", 45);
	}
	
	@Bean
	public Customer customerBean3() {
		return new Customer("Rishab", 45);
	}
}
