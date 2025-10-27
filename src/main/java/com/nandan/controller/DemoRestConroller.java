package com.nandan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestConroller {

	@GetMapping("/welcome")
	public String getMsg() {
		int i = 10/0;
		
		return "hii.. welcome to my exception handling page";
	}
	
}
