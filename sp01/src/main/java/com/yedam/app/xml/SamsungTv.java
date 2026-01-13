package com.yedam.app.xml;

public class SamsungTv implements TV{

	@Override
	public void powerOn() {
		System.out.println("삼성 TV ON");
		
	}

	@Override
	public void powerOff() {
		System.out.println("삼성 TV OFF");
		
	}

	@Override
	public void volumeUp() {
		System.out.println("삼성 TV 볼륨 UP");
		
	}

	@Override
	public void volumeDown() {
		System.out.println("삼성 TV 볼륨 DOWN");
		
	}

	@Override
	public void mute() {
		System.out.println("삼성 TV 음소거");
		
	}

}
