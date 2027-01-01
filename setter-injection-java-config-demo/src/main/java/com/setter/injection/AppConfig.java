package com.setter.injection;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

	@Bean
	public TeacherAddress teacherAddressBean() {
		TeacherAddress teacherObj = new TeacherAddress();
		teacherObj.setAddressLine1("Village Danedi Kala");
		teacherObj.setCity("Vijrahogarh");
		teacherObj.setCountry("India");
		teacherObj.setState("Madhya Pradesh");
		return teacherObj;
	}
	
	@Bean
	public Teacher teacherBean() {
		Teacher teacher = new Teacher ();
		// setter injection for primitive
		teacher.setCity("Maihar");
		teacher.setId(40);
		teacher.setName("Awdesh");
		// setter injection for object
		teacher.setTeacherAddress(teacherAddressBean());
		return teacher;
	}

}
