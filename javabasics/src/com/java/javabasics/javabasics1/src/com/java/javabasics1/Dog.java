package com.java.javabasics1;

public class Dog extends Animal{
	void bark(){
		System.out.println(name + "is barking.");
	}
	void sound(){
		System.out.println("Dog barks");//override
	}
 void sleep(){
	 System.out.println(name + "is sleeping");
 }
}
