package com.yedam.app.common.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller //Web과 관련된 Bean등록
			//Route = Endpoint(Http Method + URI)
			//		+ Service
			//		+ Return Type( View or Data )
public class URLController {
	//@RequestMapping(path="get", method=RequestMethod.GET)
	@GetMapping("get")
	@ResponseBody // AJAX
	public String getMapping(String keyword) {
		
		return "Get Method : keyword, "+keyword;
	}
	@PostMapping("post")
	@ResponseBody
	public String postMapping(String keyword) {
		return "Post Method : keyword, " + keyword;
	}
}
