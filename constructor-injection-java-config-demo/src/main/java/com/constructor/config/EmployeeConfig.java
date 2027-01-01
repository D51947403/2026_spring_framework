package com.constructor.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.constructor.injection.Address;
import com.constructor.injection.Customer;
import com.constructor.injection.Employee;

@Configuration
public class EmployeeConfig {

	// default constructor
	@Bean
	public Employee empBean1() {
		return new Employee();
		
	}
	
	@Bean
	public Employee empBean2() {
		return new Employee(102);
		
	}
	
	@Bean
	public Employee empBean3() {
		return new Employee("Nirmal");
		
	}
	
	@Bean
	public Employee empBean4() {
		return new Employee(105, "Aniket");
		
	}
	
	
	@Bean
	public Employee empBean5(Customer customer) {
		return new Employee(customer);
		
	}
	
	
	@Bean
	public Employee empBean8(@Qualifier("customerBean3")Customer customer) {
		return new Employee(customer);
		
	}
	
	@Bean
	public Employee empBean7(@Qualifier("customerBean2")Customer customer) {
		return new Employee(customer);
		
	}
	
	// by default bean 
	@Bean
	@Primary
	public Employee empBean6(Address address) {
		return new Employee(202, "Rivank",address);
		
	}
	
}
