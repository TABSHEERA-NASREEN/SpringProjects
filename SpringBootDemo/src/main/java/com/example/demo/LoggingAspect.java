package com.example.demo;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

	private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);
	
	@Before("execution(public * com.example.demo.controller.AlienController.getAliens())")
	public void logBefore() {
		System.out.println("getAliens method called");
		LOGGER.info("getAliens method called from aspect");
		
	}
	
	//if you mention only after it will get executed even if any issue arrises;
	@AfterReturning("execution(public * com.example.demo.controller.AlienController.getAliens())")
	public void logAfter() {
		System.out.println("getAliens method completed");
		LOGGER.info("getAliens method executed");
		
	}
	
	@AfterThrowing("execution(public * com.example.demo.controller.AlienController.getAliens())")
	public void logException() {
		System.out.println("Issue");
		LOGGER.info("Issue");
		
	}
	
	
}
