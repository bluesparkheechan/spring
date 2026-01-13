package com.yedam.app.emp.service;

import java.sql.Date;

import lombok.Data;

@Data
public class EmpV0 {
	private Integer employeeId;
	private String lastName;
	private String email;
	private Date hireDate;
	private String jobId;
}
