package com.mphasis.bookmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mphasis.bookmanager.service.BookService;

@Controller
public class BookPageController {
	@Autowired
	private BookService bookService;

	@GetMapping("/homepage")
	public String homepage() {
		return "homepage";
	}

	@GetMapping("/booklistpage")
	public String productpage(Model model) {
		model.addAttribute("books", bookService.getAllBooks());
		return "booklistpage";
	}

}