package com.yedam.app.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

import com.yedam.app.annotation.Chef;
import com.yedam.app.annotation.Restaurant;


public class RestaurantExample {
	public static void main(String[] args) {
		System.out.println("Spring XML방식 : DI");
		ApplicationContext ctx = new GenericXmlApplicationContext("classpath:xmlApplicationContext.xml");
		
		Restaurant res =ctx.getBean(Restaurant.class);
		res.run();
		
		//생성자 인젝션을 더 권장
		//=>생성자를 통해 DI이후 Bean을 교체할 수 없음
		// 세터 인젝션을 이용할 경우 아래 코드처럼 의도치않게 새로운 객체를 생성함 => 의존성과 상관없는 객체가 탄생하게됨.
		res.setChef(new Chef());
		res.run();
	}
}
