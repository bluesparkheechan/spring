package com.yedam.app.java;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.yedam.app.annotation.Chef;
import com.yedam.app.annotation.Restaurant;

@Configuration //Java base 설정파일.
public class JavaConfig {
	@Bean // Spring이 관리할 Bean 등록
	public Chef chef() {
		return new Chef(); //chef()로 만들어진 인스턴스를 Bean에 등록하겠다는 의미.
	}
	@Bean
	public Restaurant restaurant(Chef chef) { //내부를 뒤져보니 Chef클래스로 만들어진 인스턴스가 있음. Bean에 저장된 해당 인스턴스를 가지고 메소드를 실행한다.
		Restaurant res = new Restaurant(chef); // 내부에 chef가 연결된 형태로 인스턴스가 또 생기고 
		return res; // 최종적으로는 bean이 두개가 생기는것. 1. chef 2.chef를 주입받은 restaurant 
	}
}
