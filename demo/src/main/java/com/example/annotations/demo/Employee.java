package com.example.annotations.demo;

import org.springframework.stereotype.Component;

//instead of using Configuration and Bean, we can do another thing in this class only
//@Component //it is used on a class to create its bean
public class Employee {
    private Long id;
    public Employee(){
        System.out.println("Employee bean created: "+ this.hashCode());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}