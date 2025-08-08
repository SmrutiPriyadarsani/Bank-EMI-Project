package com.BankEMI.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BankEMI.DTO.EMITransactionDTO;
import com.BankEMI.Entity.EMITransaction;
import com.BankEMI.Repository.EMITransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EMITransactionService {
	
	@Autowired
	private EMITransactionRepository EMITransactionRepo;
	
	
	
	public String logTransaction(EMITransactionDTO dto) {
		
		EMITransaction transaction = new EMITransaction();
		transaction.setEmi(dto.getEmi());
		transaction.setPayerUserId(dto.getPayerUserId());
		transaction.setDebitAccountId(dto.getDebitAccountId());
		transaction.setCreditAccountId(dto.getCreditAccountId());
		transaction.setAmountPaid(dto.getAmountPaid());
		transaction.setPaidAt(dto.getPaidAt() != null? dto.getPaidAt():LocalDateTime.now());
		transaction.setRemark(dto.getRemark());
		transaction.setEmiStatus(dto.getEmiStatus());
		
		EMITransactionRepo.save(transaction);
		return "Transaction logged successfully";
	}
	
	public List<EMITransactionDTO>getTransactionsByUser(Long userId){
		
		return EMITransactionRepo.findByPayerUserId(userId).stream().map(transac -> {
			                                                
			                                 EMITransactionDTO dto = new EMITransactionDTO();
			                                           dto.setEmi(transac.getEmi());
			                                           dto.setDebitAccountId(transac.getDebitAccountId());
			                                           dto.setCreditAccountId(transac.getCreditAccountId());
			                                           dto.setPayerUserId(transac.getPayerUserId());
			                                           dto.setAmountPaid(transac.getAmountPaid());
			                                           dto.setEmiStatus(transac.getEmiStatus());
			                                           dto.setPaidAt(transac.getPaidAt());
			                                           dto.setRemark(transac.getRemark());
			                                           return dto;
		                                                }).collect(Collectors.toList());
	}
	
	public List<EMITransactionDTO>getTransactionsByEmi(Long emiId){
		return EMITransactionRepo.findByEmiId(emiId).stream().map(trans->{
			              
			                                     EMITransactionDTO dto = new EMITransactionDTO();
                                                  dto.setEmi(trans.getEmi());
                                                  dto.setDebitAccountId(trans.getDebitAccountId());
		                                           dto.setCreditAccountId(trans.getCreditAccountId());
		                                           dto.setPayerUserId(trans.getPayerUserId());
		                                           dto.setAmountPaid(trans.getAmountPaid());
		                                           dto.setEmiStatus(trans.getEmiStatus());
		                                           dto.setPaidAt(trans.getPaidAt());
		                                           dto.setRemark(trans.getRemark());
		                                           return dto;
		                                                 }).collect(Collectors.toList());
	}

}
