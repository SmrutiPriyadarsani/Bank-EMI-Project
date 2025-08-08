package com.BankEMI.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BankEMI.DTO.AccountDTO;
import com.BankEMI.Entity.Account;
import com.BankEMI.Entity.User;
import com.BankEMI.Repository.AccountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService {
	
	@Autowired
	private AccountRepository accountRepo;
	
	
	public String createAccount(AccountDTO dto) {
		Account account = new Account();
		
		account.setAccountNumber(dto.getAccountNumber());
		account.setBalancle(dto.getBalance());
		account.setUser(dto.getUser());
		account.setBank(dto.getBank());
		
		
		
		accountRepo.save(account);
		return "Account created successfully";
	}
	
	public List<AccountDTO>getUsersAccounts(Long userId){
		 return accountRepo.findByUserId(userId).stream().map(acc->{
			 
			                                                AccountDTO dto = new AccountDTO();
			                                                
			                                                dto.setAccountNumber(acc.getAccountNumber());
			                                                dto.setBalance(dto.getBalance());
			                                                dto.setUser(dto.getUser());
			                                                dto.setBank(acc.getBank());
			                                                
			                                                return dto;
			 
		                                                    })
		                                                    
				                                             .collect(Collectors.toList());
				 
	}
	

}
