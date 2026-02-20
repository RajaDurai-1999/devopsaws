package com.devopsaws;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
@GetMapping("GetName")
public String getName() {
		return "Devops";
	}
@GetMapping("GetValue")
public String getValue(@PathVariable int a,@PathVariable int b) {
		if(a>b) {
			return a+" is Greater than "+b;
		}
		else {
			return b+" is Greater than "+a;
		}
	}
}
