package com.example.quiz1;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan
@SpringBootApplication
@MapperScan("com.example.quiz1.mapper")
public class Quiz1Application {

    public static void main(String[] args) {
        SpringApplication.run(Quiz1Application.class, args);
    }

}
