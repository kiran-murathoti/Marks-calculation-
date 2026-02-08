package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class ServiceClass {

	public double performOperation(int s1, int s2, int s3, int s4, String operation) {
		switch(operation) {
		case "total":
			return s1+s1+s3+s4;
		case "percentage":
			return ((s1+s2+s3+s4)/400.0 )* 100;
		}
		return 0.0;
	}
}
