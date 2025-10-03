package com.example.demo.controller;
import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.UserEntity;
import com.example.demo.repo.UserRepo;

@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private UserRepo repo;

	@ModelAttribute
	public void commonUser(Principal p,Model m) {
		UserEntity entity=null;
		if(p!=null) {
			String email = p.getName();
			entity = repo.findByEmail(email);
			m.addAttribute("user",entity);
		}
		
	}

	@GetMapping("/profile")
	public String profile() {
		return "admin_profile";
	}
}
