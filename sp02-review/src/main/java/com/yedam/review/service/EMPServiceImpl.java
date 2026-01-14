package com.yedam.review.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.yedam.review.mapper.EMPMapper;
import com.yedam.review.vo.EMPVO;

@Service
public class EMPServiceImpl implements EMPService{
	private  EMPMapper empMapper;
	@Autowired
	public EMPServiceImpl(EMPMapper empMapper) {
		this.empMapper = empMapper;
	}
	public EMPServiceImpl() {}
	
	@Override
	public List<EMPVO> getEmpList() {
		
		return empMapper.selectAll();
	}
	
}
