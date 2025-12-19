package com.lzx;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.lzx.mapper")
public class MyAppBeApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyAppBeApplication.class, args);
    }

}
