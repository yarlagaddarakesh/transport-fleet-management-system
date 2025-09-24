package com.tfms.Transportation_fleet_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.tfms.Transportation_fleet_management_system.entity.User;

@Controller
public class HomeController {

	@GetMapping("/")
	public String index() {
		return "login";
	}

	@PostMapping("/login")
	public String processLogin(@ModelAttribute User user, Model model, jakarta.servlet.http.HttpSession session) {
		if ("admin".equals(user.getUsername()) && "admin123".equals(user.getPassword())) {
			session.setAttribute("loggedInUser", true);
			return "redirect:/dashboard"; // Redirect to dashboard on success
		} else {
			model.addAttribute("error", "Invalid username or password");
			return "login"; // Stay on login page with error
		}
	}

	@GetMapping("/logout")
	public String logout(jakarta.servlet.http.HttpSession session) {
		session.invalidate(); // Invalidate the session
		return "redirect:/"; // Redirect to the login page
	}
}