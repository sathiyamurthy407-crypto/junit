package com.Assert.java;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Asset {
	@BeforeEach
	public void getBefore() {
		System.out.println("Before test");
	}
	@Test
	public void getassertequals() {
		int a=2;
		int b=3;
		assertEquals(2,3);
	}
	@Test
	public void getassertnotequals() {
		int a=5;
		int b=5;
		assertNotEquals(5,5);
	}
	@Test
	public void getassertnull() {
		String a="apple";
		String b="banana";
		assertNull("apple","banana");
	}
	@Test
	public void getassertnotnull() {
		String a="null";
		String b="null";
		assertNotNull("null","null");
	}
	@Test
	public void getassertsame() {
		String a="sam";
		String b="ram";
		assertSame("sam","ram");
	}
	@Test
	public void getassertnotsame() {
		String a="orange";
		String b="orange";
		assertNotSame("orange","orange");
	}
	@Test
	public void getasserttrue() {
		int  a=1;
	int b=2;
		assertTrue(1<2);
	}
	@Test
	public void getassertfalse() {
		int a=5;
		int b=7;
		assertFalse(5<7);
	}
	@Test
	public void  getarrayequals() {
		int[]a= {2,4,6,8};
		int[]b= {7,5,3,1};
		assertArrayEquals(a,b);
	}
		
	
	

}
