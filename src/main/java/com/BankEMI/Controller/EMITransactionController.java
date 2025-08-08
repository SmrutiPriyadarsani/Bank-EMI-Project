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

import com.BankEMI.DTO.EMITransactionDTO;
import com.BankEMI.Service.EMITransactionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/emiTransactions")
@RequiredArgsConstructor
public class EMITransactionController {
	
	@Autowired
	private EMITransactionService emiTransactionService;
	
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String>ctrateTransaction(@RequestBody EMITransactionDTO dto){
		return ResponseEntity.ok(emiTransactionService.logTransaction(dto));
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<EMITransactionDTO>>getUserTransactions(@PathVariable Long userId){
		return ResponseEntity.ok(emiTransactionService.getTransactionsByUser(userId));
	}
	@GetMapping("/emi/{emiId}")
	public ResponseEntity<List<EMITransactionDTO>>getTransactionsByEmi(@PathVariable Long emiId){
		return ResponseEntity.ok(emiTransactionService.getTransactionsByEmi(emiId));
	}
	
	
	




}
