package com.yedam.app.common;

import com.yedam.app.xml.AppleTv;
import com.yedam.app.xml.SamsungTv;
import com.yedam.app.xml.TV;

public class TelevisionExample {
	public static void main(String[] args) {
		TV tv= new SamsungTv();
		tv.powerOn();
		tv.volumeUp();
		tv.volumeDown();
		tv.mute();
		tv.powerOff();
		System.out.println("========================");
		tv = new AppleTv();
		tv.powerOn();
		tv.volumeUp();
		tv.volumeDown();
		tv.mute();
		tv.powerOff();
		
	}
}
