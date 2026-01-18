package com.example.annotations.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;

@Configuration //it is a class level annotation which tells SB to read all the methods of the class and make a bean whenever @Bean is written
public class EmployeeConfig {
    //-------------------------------------------------------------------------------
    //-------------------------------------------------------------------------------
    @Bean //it is an object of a class which is stored in the ioc container. @Bean is used to create a bean of a class. we dont have to create a new object using new keyword everytime we need an Employee object.
    //this annotation alone is not sufficient to create a bean. @Configuration is also always required
    //@ConfiguraTION AND bean always come together
    public Employee getEmployeeBean(){
        return new Employee();
    }

    //------------------------------------------------------------------------------
    //------------------------------------------------------------------------------
    @Primary //yehi bean will be injected everytime
    @Bean("EmployeeBean1")
    public Employee getEmployeeBean1(){
        Employee e1=new Employee();
        e1.setId(1l);
        return e1;
    }

    @Bean("EmployeeBean2")
    public Employee getEmployeeBean2(){
        Employee e2= new Employee();
        e2.setId(2l);
        return e2;
    }
}
