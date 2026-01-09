package com.UseCalculator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculator.Calculator;

public class UseCalculator {
	Calculator c=new Calculator();
	@BeforeEach
	public void getBefore() {
		System.out.println("Before test");
	}
	@Test
	public void getAddition() {
		c.add(10, 3);
	}
	@Test
	public void getsubstraction() {
		c.sub();
	}
	@Test
	public void getmultiplication () {
		System.out.println(c.mul(98, 98));
	}
	@Test
	public void getdivision() {
		System.out.println(c.div());
	}
	@AfterEach
	public void getAfter() {
		System.out.println("After test");
	}

}
