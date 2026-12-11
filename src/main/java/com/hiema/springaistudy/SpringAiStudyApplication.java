package com.hiema.springaistudy;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@MapperScan("com.hiema.springaistudy.mapper")
@SpringBootApplication
public class SpringAiStudyApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAiStudyApplication.class, args);
    }

}
