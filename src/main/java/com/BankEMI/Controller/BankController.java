package com.BankEMI.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BankEMI.DTO.BankDTO;
import com.BankEMI.Entity.Bank;
import com.BankEMI.Service.BankService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/banks")
@RequiredArgsConstructor
public class BankController {
	
	@Autowired
	private BankService bankService;
	
	
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String>createUserProfile(@RequestBody BankDTO dto){
		return ResponseEntity.ok(bankService.createBankProfile(dto));
	}
	
	@GetMapping
	public ResponseEntity<List<BankDTO>>getAllBanks(){
		return ResponseEntity.ok(bankService.getAllBank());
	}
	@GetMapping("/{bankCode}")
	@PreAuthorize("hasAnyRole('ADMIN','STAFF')")
	public ResponseEntity<Optional<Bank>> getBankByBanCodes(@PathVariable String bankCode){
		return ResponseEntity.ok(bankService.getBankByBankCodeS(bankCode));
	}
	

}
