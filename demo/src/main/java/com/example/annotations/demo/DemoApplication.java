package com.example.annotations.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

//Instead of writing @SpringBootApplication we can write the following three
@ComponentScan //tells SB to look for all the declared beans so it can automatically detect and register them in the IOC container
@SpringBootConfiguration //allows us to create beans in the main class. has the same function as the @Component and @Bean but it is for the main class only
@EnableAutoConfiguration // this loads the important beans and classes which are required at the time of project start, without this the springboot project will not run
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
