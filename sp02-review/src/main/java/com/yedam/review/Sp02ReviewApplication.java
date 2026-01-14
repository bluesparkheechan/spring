package com.yedam.review;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = "com.yedam.review.**.mapper")
public class Sp02ReviewApplication {

	public static void main(String[] args) {
		SpringApplication.run(Sp02ReviewApplication.class, args);
	}

}
