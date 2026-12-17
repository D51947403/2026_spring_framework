package com.mainaha;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;


@SpringJUnitConfig (classes =AppConfig.class )
class HelloWorldTest {

	 @Autowired
	    private HelloWorld helloWorld;

	    @Test
	    public void testHelloWorldBeanCreation() {

	        assertNotNull(helloWorld);

	    }

	    @Test
	    public void testHelloName() {

	        assertEquals("Ashoka", helloWorld.getName());

	    }

}
