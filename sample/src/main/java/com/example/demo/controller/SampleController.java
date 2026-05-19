package com.example.demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {

	// http://localhost:9090/hello
	@GetMapping("/hello")
	public String hello() {
		return "hello";
	}
	
	// http://localhost:9090/post
	@PostMapping("/post")
	public String post() {
		return "Post Called!";
	}
	
	// http://localhost:9090/put
	@PutMapping("/put")
	public String put() {
		return "Put Called!";
	}
	
	// http://localhost:9090/delete
	@DeleteMapping("/delete")
	public String delete() {
		return "Delete Called!";
	}
	
}
