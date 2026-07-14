package com.example.springSercurity;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.springSercurity.mapper")
public class SpringSercurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSercurityApplication.class, args);
	}

}
