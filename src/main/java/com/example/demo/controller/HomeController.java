package com.example.demo.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.UserEntity;
import com.example.demo.repo.UserRepo;
import com.example.demo.service.UserService;

import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	@Autowired
	private UserService service;

	@Autowired
	private UserRepo repo;

	@GetMapping("/")
	public String indexPage() {
		return "index";
	}

	@GetMapping("/register")
	public String register(HttpSession session, Model model) {

		// Pass session message to model
		model.addAttribute("msg", session.getAttribute("msg"));

		// Clear session message immediately (flash message behavior)
		session.removeAttribute("msg");

		session.invalidate();// destroys full session
		return "register"; // Thymeleaf template name
	}

	@GetMapping("/signin")
	public String login() {
		return "login";
	}

	@ModelAttribute
	public void commonUser(Principal p, Model m) {
		UserEntity entity = null;
		if (p != null) {
			String email = p.getName();
			entity = repo.findByEmail(email);
			m.addAttribute("user", entity);
		}

	}

	/*
	 * @GetMapping("/user/profile") public String profile(Principal p,Model m) {
	 * String email = p.getName();//we get username/email UserEntity entity =
	 * repo.findByEmail(email); m.addAttribute("user",entity); return "profile"; }
	 * 
	 * @GetMapping("/user/home") public String home() { return "home"; }
	 */
	@PostMapping("/saveUser")
	public String saveUser(@ModelAttribute UserEntity user, HttpSession session) {
		UserEntity enity = service.saveUser(user);
		if (enity != null) {
			System.out.println("Save success");
			session.setAttribute("msg", "Register successfully");
		} else {
			System.out.println("error in server");
			session.setAttribute("msg", "Registration failed");
		}
		return "redirect:/register";
	}
}
