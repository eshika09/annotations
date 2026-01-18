package com.example.annotations.demo;

import org.springframework.stereotype.Repository;

@Repository //alias of @Component
//used on a class where we write queries
//we can replace @repository with @component it wont hamper any logic, but when we talk to the DB there are some exceptions that @reposittory gives in a very generic manner and @component wont really do that
public class EmployeeRepository {
    public EmployeeRepository() {
        System.out.println("EmployeeRepository bean created: "+ this.hashCode());
    }
}
