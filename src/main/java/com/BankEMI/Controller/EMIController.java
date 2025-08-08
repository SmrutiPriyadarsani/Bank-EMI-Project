package com.BankEMI.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BankEMI.DTO.EMIDTO;
import com.BankEMI.DTO.EMISummeryDTO;
import com.BankEMI.Entity.EMI;
import com.BankEMI.Service.EMIService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/emis")
@RequiredArgsConstructor
public class EMIController {
	
	@Autowired
	private EMIService emiService;
	
	
	@PostMapping("/create")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String>createEmi(@RequestBody EMIDTO dto){
		return ResponseEntity.ok(emiService.createEMI(dto));
	}
	
	@GetMapping("/user/{userId}")
	@PreAuthorize("hasAnyRole('ADMIN','STAFF')")
	public ResponseEntity<List<EMIDTO>>getUsersEmi(@PathVariable Long userId){
		return ResponseEntity.ok(emiService.getEmisByUser(userId));
	}
	
	@GetMapping("/all")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<EMI>>getAllEmis(){
		return ResponseEntity.ok(emiService.getAll());
	}
	@PutMapping("/deduct/{emiId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String>manualDeduction(@PathVariable Long emiId){
		return ResponseEntity.ok(emiService.decuctionEmi(emiId));
	}
	@GetMapping("/summery/{emiId}")
	@PreAuthorize("hasAnyRole('ADMIN','STAFF')")
	public ResponseEntity<EMISummeryDTO> getEmiSummery(@PathVariable Long emiId){
		return ResponseEntity.ok(emiService.getEmiSummer(emiId));
	}

}
