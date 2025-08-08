package com.BankEMI.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.BankEMI.DTO.BankDTO;
import com.BankEMI.Entity.Bank;
import com.BankEMI.Repository.BankRepository;


@Service

public class BankService {
	

	@Autowired
	private BankRepository bankRepo;
	
	
	public String createBankProfile(BankDTO dto) {
		
		Bank bank = new Bank();
		bank.setBankName(dto.getBankName());
		bank.setBankCode(dto.getBankCode());
		
		bankRepo.save(bank);
		return "Bank Profile Created successfully";
	}

	
	public Optional<Bank>getBankByBankCodeS(String bankCode){
		return bankRepo.findByBankCode(bankCode);
	}
	
	public List<BankDTO> getAllBank(){
		return bankRepo.findAll().stream().map(
				                        bank-> {
				                        	BankDTO dto= new BankDTO();
				                        	 dto.setBankName(bank.getBankName());
				                        	 dto.setBankCode(bank.getBankCode());
				                        	 return dto;
				                           }).collect(Collectors.toList());
	}

}
