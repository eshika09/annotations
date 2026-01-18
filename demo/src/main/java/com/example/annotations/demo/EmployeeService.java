package com.example.annotations.demo;

import org.springframework.stereotype.Service;

@Service //alias of @Component
//used on a class where we write business logic
//we can replace @service with @component kyuki it is just created for writing and identifying a class jisme business logic ho, no other functionality as such
public class EmployeeService {
    public EmployeeService() {
        System.out.println("EmployeeService bean created: "+ this.hashCode());
    }
}
