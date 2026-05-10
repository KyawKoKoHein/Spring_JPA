package com.turing.jpa.turing_jpa_mvc.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.annotation.Configuration;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Aspect
@Slf4j

//For the sake of tutorial only
public class LoggingAspect {

	@Before("execution(* com.turing.jpa.turing_jpa_mvc.controller.*.*(..))")
	public void logBefore(JoinPoint joinPoint) {
		System.err.println("In Aspect before: " + joinPoint.toString());
	}

	@After("execution(* com.turing.jpa.turing_jpa_mvc.controller.*.*(..))")
	public void logAfter(JoinPoint joinPoint) {
		System.err.println("In Aspect After: " + joinPoint.toString());
	}
	
	@Before("within(com.turing.jpa.turing_jpa_mvc.controller..*)")
	public void withinBefore(JoinPoint joinPoint) {
		System.err.println("In Aspect Within Before " + joinPoint.toString());
	}
}
