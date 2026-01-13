package com.yedam.app.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component //빈으로 등록할 클래스임을 명시적으로 표현.
public class Restaurant {
	//필드
	private Chef chef;

	//생성자
	@Autowired
	public Restaurant(Chef chef) {
		this.chef = chef;
	}
	
	public Restaurant() {
		
	}
	//메소드
	public void setChef(Chef chef) {
		this.chef= chef;
	}
	public void run() {
		chef.cooking();
	}
}
