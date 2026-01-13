package com.yedam.app.annotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfig {

	// Java base 설정파일.

	@Bean// Spring이 관리할 Bean 등록
	public Chef chef() {
		return new Chef(); // chef()로 만들어진 인스턴스를 Bean에 등록하겠다는 의미.
	}
}
