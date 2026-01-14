package com.yedam.app.common.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.yedam.app.common.UserVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class ParameterController {

	// 커맨드 객체 QueryString(질의문자형)
	// format : key=value&key=value&key=value...
	// Content-type = application/x-www-form-urlencoded
	// Http Method : 전부 가능

	// 1)커맨드객체 : 어노테이션x, 객체타입
	@RequestMapping("comobj")
	@ResponseBody
	public String commandObject(UserVO user) { // 1)new연산자로 인스턴스생성 2)parsing한 값을 setter 이용하여 삽입
		log.info("path : /comobj");
		log.info("= name : " + user.getName());
		log.info("= age : " + user.getAge());
		log.info(user.toString());
		return "home";
	}
	// 2)RequestParam : @존재(default).기본 데이터형(단일 값(String,Wrapper클래스))

	@RequestMapping("reqparam")
	@ResponseBody
	public String reqparam(@RequestParam String name, Integer age,
			@RequestParam(defaultValue = "메시지가 입력되지 았았노라", value = "msg") String message) { // @RequestParam이 있다면 생략이
																							// 불가능해진다.
		log.info("path : /reqparam");
		log.info("= name : " + name);
		log.info("= age : " + age);
		log.info("=message : " + message);
		return "배배진진욱욱";
	}
	// Content-type : 모든 경우의 수 가능, URI에 값을 포함.
	// Http Method : 모든 메소드 가능
	// 3) @PathVariable : @반드시사용, 기본 데이터형(단일 값)
	@RequestMapping("pathval/{name}")
	@ResponseBody
	public String pathVariable(@PathVariable String name) {
		log.info("path : /path/{name}");
		log.info("= name : "+ name);
		return "김김현현태태";
	}
	
	// JSON
	// format : { "key" : "value",.....}
	//          or []
	// Content-type : application/json
	// Http Method : POST, PUT
	// @RequestBody : @반드시 사용, 객체, 배열(List포함)
	@PostMapping("resbody")
	@ResponseBody
	public Map<String, Object> requestBody(@RequestBody UserVO user){
		Map<String, Object> map = new HashMap<>();
		map.put("path", "resbody");
		map.put("data", user);
		return map;
	}
}
