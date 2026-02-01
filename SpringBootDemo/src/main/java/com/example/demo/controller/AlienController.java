package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.AlienRepo;
import com.example.demo.model.Alien;

@RestController
public class AlienController {

	@Autowired
	private AlienRepo repo;
	
	@GetMapping("aliens")
	@ResponseBody
	public List<Alien> getAliens(){
		List<Alien> aliens = repo.findAll();
		return aliens;
	}
	
	
	@GetMapping("alien/{id}")
	public Alien getAlien(@PathVariable("id") String id){
		Alien alien = repo.findById(id).orElse(new Alien());
		return alien;
	}
	
	@PostMapping("alien")
	@ResponseBody
	public Alien addAlien(Alien alien){
		repo.save(alien);
		return alien;
	}
	
}
