package com.example.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.stereotype.Component;
import jakarta.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Component
@Entity
public class Alien {
	

	
//	@Autowired
//	Laptop lap;
//	
	@Id
	private String id;
	private String name;
	
	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}



	public Alien() {
		
	}
	@Override
	public String toString() {
		return "Alien [id=" + id + ", name=" + name + "]";
	}

	public void code() {
		System.out.println("I am coding");
		//lap.compile();
		
	}

}
