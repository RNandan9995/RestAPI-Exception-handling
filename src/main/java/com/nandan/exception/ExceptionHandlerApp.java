package com.nandan.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerApp {

	@ExceptionHandler(value = Exception.class)
	public ResponseEntity<ErrorInforPage> handleException(Exception e) {
		String msgString = e.getMessage();
		ErrorInforPage errorInforPage = new ErrorInforPage();

		errorInforPage.setCode("SBIEX0004");
		errorInforPage.setMsg(msgString);
		errorInforPage.setDate(LocalDateTime.now());
		return new ResponseEntity<ErrorInforPage>(errorInforPage, HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
