package com.yedam.app.xml;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class TelevisionExample {
	public static void main(String[] args) {
		System.out.println("Spring XML 방식");
		//ApplicationContext는 컨테이너를 작동시키는 방식을 가지고 있는 인터페이스임.(원래는 자동생성)
		ApplicationContext ctx = new GenericXmlApplicationContext("classpath:xmlApplicationContext.xml");
									//GenericXmlApplicationContext("경로")해당 경로에 있는 컨테이너를 실행하겠음. 경로에 있는 컨테이너 안의 Bean의 class를 찾아서 실행시킴.
		
		TV tv=  (TV) ctx.getBean("samsungTv"); //getBean은 id, class 두가지 방식으로 가져올 수 있음.
		tv.powerOn();
		tv.volumeUp();
		tv.volumeDown();
		tv.mute();
		tv.powerOff();
		tv= (TV) ctx.getBean("appleTv");
		tv.powerOn();
		tv.volumeUp();
		tv.volumeDown();
		tv.mute();
		tv.powerOff();
	}
}
