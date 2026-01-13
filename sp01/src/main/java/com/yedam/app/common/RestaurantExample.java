package com.yedam.app.common;

public class RestaurantExample {
	public static void main(String[] args) {
		System.out.println("일반적인 방식");
		//생성자
		Chef chef = new Chef();
		Restaurant rs = new Restaurant(chef);
		rs.run();
		
		//셋터
		Restaurant sec = new Restaurant();
		sec.setChef(chef);
		rs.run();
	}
}
