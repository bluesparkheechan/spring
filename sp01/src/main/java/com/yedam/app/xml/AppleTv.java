package com.yedam.app.xml;

public class AppleTv implements TV {

	@Override
	public void powerOn() {
		System.out.println("애플 TV ON");
		
	}

	@Override
	public void powerOff() {
		System.out.println("애플 TV OFF");
		
	}

	@Override
	public void volumeUp() {
		System.out.println("애플 TV 볼륨 UP");
		
	}

	@Override
	public void volumeDown() {
		System.out.println("애플 TV 볼륨 DOWN");
		
	}

	@Override
	public void mute() {
		System.out.println("애플 TV 음소거");
		
	}

}
