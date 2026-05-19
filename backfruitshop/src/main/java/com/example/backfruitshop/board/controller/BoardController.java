package com.example.backfruitshop.board.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BoardController {

	@GetMapping(value = "/board/list")
	public String test() {
		return "BoardController";
	}
}
