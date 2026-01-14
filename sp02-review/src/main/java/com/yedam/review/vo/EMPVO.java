package com.yedam.review.vo;

import java.sql.Date;

import lombok.Data;

@Data
public class EMPVO {
	private Integer employeeId;
	private String lastName;
	private String email;
	private Date hireDate;
	private String jobId;
}
