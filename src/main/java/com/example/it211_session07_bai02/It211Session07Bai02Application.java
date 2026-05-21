package com.example.it211_session07_bai02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.aopdemo", "com.example.it211_session07_bai02"})
@EnableAspectJAutoProxy
public class It211Session07Bai02Application {

    public static void main(String[] args) {
        SpringApplication.run(It211Session07Bai02Application.class, args);
    }

}
