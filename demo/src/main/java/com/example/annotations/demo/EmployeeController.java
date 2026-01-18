package com.example.annotations.demo;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController //alias of @Component
//used on a class where we create APIs
//we cant replace this with @Component because API nahi bana payega @Component and RestController has that task also
public class EmployeeController {
    public EmployeeController() {
        System.out.println("EmployeeController bean created: "+ this.hashCode());
    }
    //---------------------------------------------------------------------------------------------
    //---------------------------------------------------------------------------------------------
    //* Suppose i want to use my Employee Bean in this class
    //Method 1: Employee e= new Employee(); but i have already put @Component on the Employee class so we will do
    //@Autowired //used to inject dependency from IOC container into some field, also called dependency injection
    //private Employee employee;

    @GetMapping("/employee")
    public int getEmployee(){
        //this method will work and we will get the hashcode indicating that created bean in the ioc has been used
        //if we would have created an object of employee using new toh har baar alag hashcode aata, but since we are using the same so rerun karne pe bhi same hi hashcode aayega
        return employee.hashCode();
    }
    //----------------------------------------------------------------------
    //----------------------------------------------------------------------
    //*Suppose maine Employee pe se @Component hata diya and EmployeeConfiguration mei @Configuration and @Bean ka use karke class ke andar do beans declare kiye, and yaha pe bean inject karne ke liye @Autowired ka use kiya, so how will the SB know ki dono mei se konsa bean inject karna hai
    //open EmployeeConfig
//    @Autowired
//    @Qualifier("EmployeeBean1") //jo bhi bean chahiye uska naam likhdo config class mei se usi ki details aayengi fir and woi wala bean inject hoga from IOC. Qualifier is used to select one bean from multiple beans
//    private Employee employee;
//
//    @GetMapping("/qualifier-annotation")
//    public Long getEmployeeID(){
//        return employee.getId();
//    }
    //------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------
    //*Now suppose i dont want to use qualifier and set a default bean to be used among the various multiple beans in the configuration class then i can use @Primary above that bean from the config class
    @Autowired
    private Employee employee; // e1 ki hi details aayengi cuz that is set as primary

    @GetMapping("/primary-annotation")
    public Long getEmployeeID(){
        return employee.getId();
    }

    //------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------
    //*In the DemoApplication class, see how SBApplication annotation works.

    //------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------
    //*Suppose i want to create a new Employee without using its bean so we can also create it using @PostMapping
    @PostMapping("/employee")
    public void createEmployee(@RequestBody //this is used to map data sent in the API request to the method argument
                                   Employee employee){
    }

    //------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------
    //*Suppose we want to handle exceptions globally for all our APIs and give a customised exception message on the console,
    //then we can create a class like GlobalExceptionHandler and then in that we can use some annotations there.
    //checkout the GlobalExceptionHandler class.

    //------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------
    //*Some of the annotations of Lombok are:-
    //@NoArgsConstructor
//    @AllArgsConstructor
//    @RequiredArgsConstructor
//    @Data
//    @Builder
//    @ToString
//    @NoArgsConstructor
//    @EqualsAndHashCode



}
