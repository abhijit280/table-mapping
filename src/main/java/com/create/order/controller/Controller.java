package com.create.order.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.create.order.all.request.UserRequest;
import com.create.order.user.service.UserService;

@RestController
@RequestMapping("createUser")
public class Controller {

	private final UserService userService;
	public Controller(UserService userService) {
		this.userService = userService;
	}
	@PostMapping("createUser-or")
	public String createUser(@RequestBody UserRequest request) {
		String result = userService.createUser(request);
		if (result != null) {
			return "Added Succesful";
		}
		return null;
	}
	@GetMapping("search")
	public String findUser(@RequestParam("userName") String name) {
		String result = userService.findUser(name);
		if (result != null) {
			return "find succesfull";
		}
		return null;
	}
	@GetMapping("searchForOrder")
	public String findOrderByUserName(@RequestParam("userName") String name) {
		String result = userService.orderByUserName(name);
		if (result != null) {
			return result+ "  /nfind succesfull";
		}
		return null;
	}
}
