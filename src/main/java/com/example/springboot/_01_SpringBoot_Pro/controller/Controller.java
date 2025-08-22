package com.example.springboot._01_SpringBoot_Pro.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@PostMapping("creation")
	public String create() {
		return "Creation of the table";
	}
	@GetMapping("show")
	public String read() {
		return "Showing of the table";
	}
	@PutMapping("updating")
	public String update() {
		return "Updating of the table";
	}
	@DeleteMapping("deletion")
	public String delete() {
		return "Deleting of the tables";
	}
}
