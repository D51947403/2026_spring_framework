package com.constructor.injection;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.constructor.config.AppConfig;

public class ConstructorInjectionDemo {

	public static void main(String[] args) {
		System.out.println("setter injection with java config demo");
		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {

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
			
			Employee emp7 = context.getBean( "empBean7",Employee.class);

			emp7.displayCustomer();
			
			Employee empPrimary = context.getBean( Employee.class);

			empPrimary.displayAddress();
			
			Question questionObjPrimary = context.getBean(Question.class);
			System.out.println("questionObjPrimary : "+questionObjPrimary);

			Question questionObj = context.getBean("questionBeanList", Question.class);

			questionObj.displayInfo();
			
			

			QuestionDemo questionDemoObj = context.getBean("questionDemoBean", QuestionDemo.class);

			questionDemoObj.displayDemoInfo();
			
			QuestionDemo questionDemoBeanQualifier = context.getBean("questionDemoBeanQualifier", QuestionDemo.class);

			questionDemoBeanQualifier.displayDemoInfo();

		}

	}

}
