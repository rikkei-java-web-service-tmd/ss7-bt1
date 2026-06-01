package com.rk.bt1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
@ComponentScan(basePackages = {"com.rk.bt1", "com.bank.digital"})
public class Bt1Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt1Application.class, args);
    }

}
