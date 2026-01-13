package com.yedam.app.emp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yedam.app.emp.mapper.EmpMapper;
import com.yedam.app.emp.service.EmpService;
import com.yedam.app.emp.service.EmpV0;

@Service //비즈니스 로직(실제 기능)에 해당하는 객체를 의미
		 //AOP를 적용하는 객체를 의미
public class EmpServiceImpl implements EmpService {
	private EmpMapper empMapper;
	
	@Autowired //생성자가 하나일 경우 무조건 생성자 주입
	public EmpServiceImpl(EmpMapper empMapper) {
		this.empMapper = empMapper;
	}
	public EmpServiceImpl() {}
	
	@Override
	public List<EmpV0> findAll() {
		//전체 사원 조회
		return empMapper.selectAll();
	}

}
