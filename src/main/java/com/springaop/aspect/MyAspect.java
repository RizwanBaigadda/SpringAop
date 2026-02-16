package com.springaop.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;

import org.aspectj.lang.annotation.Before;

@Aspect
public class MyAspect {

	@Before("execution (* com.springjdbc.SpringAop.aop.Myinterfaceimple.makepayment())")
	public void springBefore() {
		System.out.println("before payment");
	}

	@After("execution (* com.springjdbc.SpringAop.aop.Myinterfaceimple.makepayment())")
	public void springafter() {
		System.out.println("after payment");
	}
}
