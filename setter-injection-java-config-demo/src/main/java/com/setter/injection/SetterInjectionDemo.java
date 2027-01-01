package com.setter.injection;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SetterInjectionDemo {
	public static void main(String[] args) {

		System.out.println("setter injection with java config demo");
		 try (AnnotationConfigApplicationContext context =
	                new AnnotationConfigApplicationContext(AppConfig.class)) {

				Teacher teacherDemo = context.getBean(Teacher.class);

				teacherDemo.displayTeacher();
				
				TeacherAddress  teacherAddress= teacherDemo.getTeacherAddress();
				
				teacherAddress.displayTeacherAddress();


	        }
	    }
		
}
