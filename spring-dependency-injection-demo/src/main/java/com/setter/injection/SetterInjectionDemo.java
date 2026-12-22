package com.setter.injection;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SetterInjectionDemo {
	public static void main(String[] args) {
		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContextSetter.xml")) {
			
			Teacher teacherDemo = context.getBean("teacherBean", Teacher.class);

			teacherDemo.displayTeacher(); //20 Arun ghaziabad
			
			Teacher teacherBeanWithAddress = context.getBean("teacherBeanWithAddress", Teacher.class);

			TeacherAddress  teacherAddress= teacherBeanWithAddress.getTeacherAddress();
			
			teacherBeanWithAddress.displayTeacher(); //30 Tarun Raipur
			
			teacherAddress.displayTeacherAddress(); //51,Lohianagar Ghaziabad UP India

		}
		
	}
}
