package com.yedam.app.java;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.yedam.app.annotation.Restaurant;

public class RestaurantExample {
	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(JavaConfig.class);
		
		Restaurant res = ctx.getBean(Restaurant.class);
		res.run();
	}
}
