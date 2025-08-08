package com.BankEMI.Controller;


import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BankEMI.DTO.UserDTO;
import com.BankEMI.DTO.UserLoginRequestDTO;
import com.BankEMI.DTO.UserLoginResponseDTO;
import com.BankEMI.Service.UserAuthenticationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/authentication")
@RequiredArgsConstructor
public class UserAuthenticationController {

	
	@Autowired
	private UserAuthenticationService userAuthService;
	
	
	@PostMapping("/register")
	public ResponseEntity<String>register(@RequestBody UserDTO dto){
		userAuthService.register(dto);
		return ResponseEntity.ok("User Registration successfull");
	}
	
	@PostMapping("/login")
	public ResponseEntity<UserLoginResponseDTO> login(@RequestBody UserLoginRequestDTO req){
		return ResponseEntity.ok(userAuthService.login(req));
	}
	
	@PostMapping("/logout")
	public ResponseEntity<String>logout(HttpServletRequest request){
		
		return ResponseEntity.ok(userAuthService.logout(request));
	}
}
