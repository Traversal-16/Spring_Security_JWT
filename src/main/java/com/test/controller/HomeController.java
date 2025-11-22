package com.test.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.test.model.AuthRequest;
import com.test.model.AuthResponse;
import com.test.util.JwtUtil;

@Controller
@ResponseBody
public class HomeController 
{
	@Autowired
	private AuthenticationManager authManager;
	@Autowired
	private JwtUtil jwtUtil;
	
	 @PostMapping("/login")
	    public String login(@RequestBody AuthRequest request) {

	        Authentication auth = authManager.authenticate(
	                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
	        );

	        if (auth.isAuthenticated()) {
	            return jwtUtil.generateToken(request.getUsername());
	        } else {
	            throw new RuntimeException("Invalid login");
	        }
	    }
	 
	@GetMapping("/hello")
	public ResponseEntity<String> home()
	{
		return new ResponseEntity<>("Hello ! Secured Endpoint",HttpStatus.OK);
	}
}
