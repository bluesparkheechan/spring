package com.yedam.app.emp.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.yedam.app.emp.service.EmpService;
import com.yedam.app.emp.service.EmpV0;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor // Lombok => final 필드를 활용한 생성자
@Controller // Router역할을 하는 객체
public class EmpController {
	private final EmpService empService;
	
	@GetMapping("/empList")
	public String empList(Model model) {
		List<EmpV0> list = empService.findAll();
		model.addAttribute("emps", list);
		return "empList"; //Spring은 Page를 필요로하고 return하고 있는 empList는 페이지를 가리킨다.
	}
}
