package com.yedam.app.emp.mapper;

import java.util.List;

import com.yedam.app.emp.service.EmpV0;

public interface EmpMapper {
	//전체조회

	public List<EmpV0> selectAll();
}
