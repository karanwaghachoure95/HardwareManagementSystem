package com.example.hardwarweService.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.hardwarweService.entity.Register;
import com.example.hardwarweService.service.HardwareService;

@Controller
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class HardwareController {

	@Autowired
	private HardwareService service;
	
	@PostMapping("/register")
	@ResponseBody
	public Map<String, Object> register(@RequestBody Register user) {
	    String result = service.save(user); 
	    Map<String, Object> response = new HashMap<>();

	    if ("success".equals(result)) {
	        response.put("save", true);
	        response.put("message", "Registered successfully!");
	    } else if ("duplicate".equals(result)) {
	        response.put("save", false);
	        response.put("message", "Duplicate record found! Username already taken.");
	    } else {
	        response.put("save", false);
	        response.put("message", "Internal server error.");
	    }
	    return response;
	}
	
	 @PostMapping("/login")
	 @ResponseBody
	    public Map<String, Object> login(@RequestBody Map<String, String> credentials) {
	        String username = credentials.get("username");
	        String password = credentials.get("password");

	        Map<String, Object> response = new HashMap<>();
                          
	      Register user = service.findByUsernameAndPassword(username,password);
	        
	        if(user.getUsername().equals(username) && user.getPassword().equals(password)) {
	            response.put("success", true);
	        } else {
	            response.put("success", false);
	        }

	        return response;
	    }
}
