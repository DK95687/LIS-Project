//
//package com.lis.lisproject;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class LisprojectApplication {
//
//    public static void main(String[] args) {
//        SpringApplication.run(
//                LisprojectApplication.class,
//                args
//        );
//    }
//}



package com.lis.lisproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class LisprojectApplication {

    public static void main(String[] args) {
        SpringApplication.run(LisprojectApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void showSwaggerUrl() {
        System.out.println("Swagger UI: http://localhost:8080/swagger-ui.html");
        System.out.println("Swagger API Docs: http://localhost:8080/v3/api-docs");
    }
}

