package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.service.ServiceClass;

@Controller
public class ControllerClass {
	@Autowired
	ServiceClass ser;
	
	@GetMapping("/")
	String homePage() {
		return "home";
	}
	
	@RequestMapping("/result")
	String DisplayDetails(@RequestParam int sub1, 
			@RequestParam int sub2, @RequestParam int sub3, 
			@RequestParam int sub4,@RequestParam String perform, 
			Model m) {
		    double res = ser.performOperation(sub1,sub2,sub3,sub4,perform);
		    m.addAttribute("msg", res);
		    return "resultSet";
	}

}
