package com.calculator;

public class Calculator {
	public void add(int a,int b) {
		System.out.println(a+b);
	}
	public void sub() {
		int a=10;
		int b=2;
		System.out.println(a-b);
	}
	public int mul(int a,int b) {
		return(a*b);
	}
	public String div() {
		int a=10;
		int b=2;
		return "quotient is"+a/b;
	}

}
