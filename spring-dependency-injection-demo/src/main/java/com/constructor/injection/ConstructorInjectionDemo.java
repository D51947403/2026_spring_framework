package com.constructor.injection;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ConstructorInjectionDemo {

	public static void main(String[] args) {
		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {

			Employee emp1 = context.getBean("empBean1", Employee.class);

			Employee emp2 = context.getBean("empBean2", Employee.class);

			Employee emp3 = context.getBean("empBean3", Employee.class);

			Employee emp4 = context.getBean("empBean4", Employee.class);

			emp1.show();

			emp2.show();

			emp3.show();

			emp4.show();

			Employee emp5 = context.getBean("empBean5", Employee.class);

			emp5.displayCustomer();

			Employee emp6 = context.getBean("empBean6", Employee.class);

			emp6.displayAddress();

			Question questionObj = context.getBean("questionBean", Question.class);

			questionObj.displayInfo();

			QuestionDemo questionDemoObj = context.getBean("questionDemoBean", QuestionDemo.class);

			questionDemoObj.displayDemoInfo();

		}

	}

}
