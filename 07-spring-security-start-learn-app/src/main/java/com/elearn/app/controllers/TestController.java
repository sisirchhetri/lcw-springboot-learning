package com.elearn.app.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/test")
//@PreAuthorize(value = "hasRole('ADMIN')") Class Level Also Can be Applied
public class TestController {
	
	@PostMapping(value = "/test")
	@PreAuthorize(value = "hasRole('ADMIN')") //Exception 
	public String test() {
		return "test";
	}
	
	@GetMapping(value = "/test")
	@PreAuthorize(value = "hasRole('GUEST')")
	public String testForGuest() {
		return "testing for guest";
	}
	
	
	@GetMapping("/all")
	public String openAPI() {
		return "open api";
	}
	
	

}
