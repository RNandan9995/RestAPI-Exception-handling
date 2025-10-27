package com.nandan.exception;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorInforPage {

	
	private String code;
	
	private String msg;
	
	private LocalDateTime date;
	
}
