package com.retail.retailsystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.retail.retailsystem.dao")
@SpringBootApplication
public class    RetailSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(RetailSystemApplication.class, args);
    }
}