package com.yedam.review.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.yedam.review.service.EMPService;
import com.yedam.review.vo.EMPVO;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class EMPController {
	private final EMPService empService;
	
	@GetMapping("/empList")
	public String empList(Model model) {
		List<EMPVO>list = empService.getEmpList();
		model.addAttribute("emps", list);
		return "empList";
	}
}
