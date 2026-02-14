package com.example.SpringBootRESTAPI;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

	@GetMapping("/hello")
	public String hello() {
		return "Hello World !";
	}
	
	@GetMapping("/hello-bean")
	public HelloWorldBean helloBean() {
		return new HelloWorldBean("Hello World Bean Spring Boot and REST API !");
	}
	
	@GetMapping("/hello-bean/path-variable/{name}")
	public HelloWorldBean helloBeanPathVariable(@PathVariable String name) {
		return new HelloWorldBean(String.format("Hello World Bean, %s !", name));
	}
}