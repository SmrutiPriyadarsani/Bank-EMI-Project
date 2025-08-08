package com.BankEMI.Service;

import javax.servlet.http.HttpServletRequest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.BankEMI.DTO.UserDTO;
import com.BankEMI.DTO.UserLoginRequestDTO;
import com.BankEMI.DTO.UserLoginResponseDTO;
import com.BankEMI.Entity.User;
import com.BankEMI.Repository.UserRepository;
import com.BankEMI.Security.JWTUtil;
import com.BankEMI.Security.TokenBlackList;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserAuthenticationService {
	
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private JWTUtil jwtUtil;
	@Autowired
	private TokenBlackList tokenBlackList;
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	public String register (UserDTO dto) {
		if(userRepo.findByUserName(dto.getUserName()).isPresent()){
			throw new RuntimeException("UserName already exist");
		}
		User user = new User();
		user.setUserName(dto.getUserName());
		user.setUserEmail(dto.getUserEmail());
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
		user.setRole(dto.getRole());
		user.setBank(dto.getBank());
		
		
		userRepo.save(user);
		return "User registed successful";
	}
	
	
	public UserLoginResponseDTO login(UserLoginRequestDTO req) {
		
		User user = userRepo.findByUserEmail(req.getUserEmail()).orElseThrow(()-> new RuntimeException("User not found"));
		
		if(!passwordEncoder.matches(req.getPassword(),user.getPassword())) {
			throw new RuntimeException("Invalid credential");
		}
		
		String token = jwtUtil.generationToken(user.getUserName());
		UserLoginResponseDTO response = new UserLoginResponseDTO();
		
		response.setToken(token);
		response.setMessage("Login successful");
		return response;
	}
	
	
	public String logout(HttpServletRequest request) {
		
		String authHeader =request.getHeader("Authraization");
		
		if(authHeader != null && authHeader.startsWith("Bearer")) {
			String token = authHeader.substring(7);
			if(jwtUtil.validToken(token)) {
				tokenBlackList.add(token);
				return "Logout successfull";
			}else {
				return "Invalid token";
			}
		}
		return "Authraization token missing";
	}
	

}
