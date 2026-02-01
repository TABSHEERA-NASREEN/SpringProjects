package com.example.SpringDemo;

public class Alien {
	private int age;
	//for keeping a default value we will add a property tag in bean
	
	
	
	private Computer com;
	//object created will be based on bean tag mention there what obj u want
	
	public Alien() {
		System.out.println("Alien object  created");
	}
	
	//for constructor with params we will add constructor ref in bean 
//	public Alien(int age) {
//		this.age=age;
//	}
	

	public Computer getCom() {
		return com;
	}

	public void setCom(Computer com) {
		this.com = com;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	public void show() {
		System.out.println(" i am coding");
		com.compile();
	}

}
