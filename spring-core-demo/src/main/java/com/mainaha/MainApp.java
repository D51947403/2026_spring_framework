package com.mainaha;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        // Create Spring IoC Container
        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class)) {

            // Get Bean from Spring Container
            HelloWorld hello =
                    context.getBean(HelloWorld.class);

            // Call method
            hello.sayHello();
        }
    }
}