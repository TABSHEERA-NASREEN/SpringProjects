package com.example.demo;

import java.net.http.HttpRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.model.Alien;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	@Autowired
	private AlienRepo repo;

	@RequestMapping("/")
	public String home() {
		return "index";

	}

	@RequestMapping("add")
	public ModelAndView add(@RequestParam("num1") int i, @RequestParam("num2") int j, HttpSession session) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("result");
		int k = i+j;
		mv.addObject("num3",k);
		return mv;
	}
	
//	@RequestMapping("add")
//	public String add(@RequestParam("num1") int i, @RequestParam("num2") int j, Model m) { //Modelmap also works
//     	int k = i+j;		
//		m.addAttribute("num3",k);
//		return "result";
//	}

//	@RequestMapping("addAlien")
//	public String addAlien(@ModelAttribute Alien a, Model m) {
//	    m.addAttribute("alien",a);
//		return "result";
//	}
	
	//@PostMapping("addAlien') -> for post requests
	//@RequestMapping("addAlien") -> accepts both get and post
	//@RequestMapping("addAlien",methodRequestMethod.GET) ->accepts only get
	//@RequestMapping("addAlien",methodRequestMethod.POST) ->accepts only POST
	
	@PostMapping("addAlien")
	public String addAlien(@ModelAttribute Alien a) {
		repo.save(a);
	   return "result";
	}
	
	
	@GetMapping("getAliens") 
	public String getAliens(Model m) {
		m.addAttribute("results",repo.findAll());
		return "showAliens";
	}
	

	@SuppressWarnings("deprecation")
	@GetMapping("getAlien") 
	public String getAlien(@RequestParam String id, Model m) {
		m.addAttribute("results",repo.getOne(id));
		return "showAliens";
	}
	
	@SuppressWarnings("deprecation")
	@GetMapping("getAlienByName") 
	public String getAlienByName(@RequestParam String name, Model m) {
		m.addAttribute("results",repo.findByName(name));
		//m.addAttribute("results",repo.find(name));
		return "showAliens";
	}
	
	
	
	@ModelAttribute
	public void modelData(Model m) {
		m.addAttribute("name", "Aliens");
	}


}
