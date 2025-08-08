package com.BankEMI.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BankEMI.DTO.AccountDTO;
import com.BankEMI.Entity.User;
import com.BankEMI.Service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
	
	@Autowired
	private AccountService accountService;
	
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String>createAccount(@RequestBody AccountDTO dto){
		return ResponseEntity.ok(accountService.createAccount(dto));
	}
	
	@GetMapping("/{userId}")
	@PreAuthorize("hasAnyRole('ADMIN','STAFF')")
	public ResponseEntity<List<AccountDTO>>getUsersByUserId(@PathVariable Long userId){
		return ResponseEntity.ok(accountService.getUsersAccounts(userId));
	}
	
}
