package com.BankEMI.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.BankEMI.DTO.EMIDTO;
import com.BankEMI.DTO.EMISummeryDTO;
import com.BankEMI.DTO.EMITransactionDTO;
import com.BankEMI.Entity.EMI;
import com.BankEMI.Enum.EMIType;
import com.BankEMI.Repository.EMIRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class EMIService {
	
	@Autowired
	private EMIRepository emiRepo;
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private EmailService emailService;
	
	
	@Value("${account.service.url}")
    private String accountServiceBaseUrl;

    @Value("${transaction.service.url}")
    private String transactionServiceBaseUrl;
	
	
	public String createEMI(EMIDTO dto) {
		
	int totalEmis = dto.getTotalAmount().divide(dto.getEmiAmount(),0,RoundingMode.CEILING).intValue();
		
		EMI emi = new EMI();
		emi.setUsers(dto.getUsers());
		emi.setUserEmail(dto.getUserEmail());
		emi.setDebitAccountId(dto.getDebitAccountId());
		emi.setCreditAccountId(dto.getCreditAccountId());
		emi.setTotalAmout(dto.getTotalAmount());
		emi.setEmiAmount(dto.getEmiAmount());
		emi.setEmiType(dto.getEmiType());
		emi.setTotalEmis(totalEmis);
		emi.setCreditedDate(dto.getCreditedDate());
		
		emiRepo.save(emi);
		return "EMI plan created";
	}
	public List<EMIDTO>getEmisByUser(Long userId){
		return emiRepo.findByUserId(userId).stream().map(e->{
			                     EMIDTO dto = new EMIDTO();
			                     dto.setUsers(e.getUsers());
			                     dto.setDebitAccountId(e.getDebitAccountId());
			                     dto.setCreditAccountId(e.getCreditAccountId());
			                     dto.setEmiAmount(e.getEmiAmount());
			                     dto.setEmiType(e.getEmiType());
			                     dto.setTotalAmount(e.getTotalAmout());
			                     dto.setTotalEmis(e.getTotalEmis());
			                     return dto;
			    
		                       }).collect(Collectors.toList());
		                                               
	}
	
	public List<EMI>getAll(){
		return emiRepo.findAll();
	}
	
	
	public String decuctionEmi(Long emiId) {
		EMI emi = emiRepo.findById(emiId).orElseThrow(()-> new RuntimeException("EMI not fount"));
		
		String balanceUrl = accountServiceBaseUrl+"/balance/"+emi.getDebitAccountId();
		BigDecimal balance = restTemplate.getForObject(balanceUrl, BigDecimal.class);
		
		
		if(balance == null) {
			return "Failed to retrive balance";
		}
		if(balance.compareTo(emi.getEmiAmount())< 0 ) {
			emailService.send(emi.getUserEmail(), "EMI Deduction failed","Your EMI of Rs"+emi.getEmiAmount()+"could not be deducted due to insufficient balance.");
			return "Insufficient balance";
		}
		
		String debitUrl = accountServiceBaseUrl +"/debit";

		Map<String,Object>debitRequest = new HashMap<>();
		debitRequest.put("debitAccountId", emi.getDebitAccountId());
		debitRequest.put("emiAmount", emi.getEmiAmount());
		
		restTemplate.patchForObject(debitUrl, debitRequest, String.class);
		
		
		String creditUrl = accountServiceBaseUrl +"/credit";
		
		Map<String,Object>creditRequest=new HashMap<>();
		creditRequest.put("creditAccountId", emi.getCreditAccountId());
		creditRequest.put("emiAmount", emi.getEmiAmount());
		
		restTemplate.patchForObject(creditUrl, creditRequest, String.class);
		
		
		String remark = "EMI deduction for user:" + emi.getUsers();
		Map<String,Object>transactionRequest = new HashMap<>();
		transactionRequest.put("emiId",emi.getId());
		transactionRequest.put("payerUser",emi.getUsers());
		transactionRequest.put("debitAcountId",emi.getDebitAccountId());
		transactionRequest.put("creditAccountId",emi.getCreditAccountId());
		transactionRequest.put("amountPaid",emi.getEmiAmount());
		transactionRequest.put("remark",remark);
		String transactionUrl = transactionServiceBaseUrl+"/transactions";
		
		restTemplate.postForObject(transactionUrl,transactionRequest,String.class);
		
		return "EMI deducted successful";
	}
	 
	
	@Scheduled(cron = "0 30 2 * * ?")
	public void processDailyEmis() {
		List<EMI>emis =emiRepo.findAll();
		
		
		for(EMI emi :emis) {
			if(emi.getEmiType()==EMIType.DAILY) {
				try {
				
					String result = decuctionEmi(emi.getId());
					System.out.println("Schesuled EMI deduction[ID="+emi.getId()+"]:" + result);
					
				} catch (Exception e) {
					System.out.println("Failed EMI deductiom [ID=" + emi.getId() +"]:" + e.getMessage());
				}
			}
		}
	}
	@Scheduled(cron = "0 0 0 1 * *")
	public void processMonthlyEmis() {
		List<EMI> emis = emiRepo.findAll();
		
		for(EMI emi :emis) {
			if(emi.getEmiType()==EMIType.MONTHLY) {
				try {
					String result = decuctionEmi(emi.getId());
					System.out.println("Monthly Emi deducted(ID" + emi.getId()+"):" + result);
					
				} catch (Exception e) {
					System.out.println("Monthly Emi failed (ID"+emi.getId()+")"+e.getMessage());
				}
			}
		}
	}
	
	@Scheduled(cron = "0 0 0 * * ?")
	public void processScheduledEmis() {
		List<EMI>emis = emiRepo.findAll();
		
		for(EMI emi : emis) {
			
				if(sholudDeductionToday(emi)) {
					decuctionEmi(emi.getId());	
				}
		    }
	}
	
	private boolean sholudDeductionToday(EMI emi) {
		return emi.getCreditedDate().getDayOfMonth()==LocalDate.now().getDayOfMonth();
	}
	
	
	public EMISummeryDTO getEmiSummer(Long emiId) {
		EMI emi = emiRepo.findById(emiId).orElseThrow(()->new RuntimeException("EMI not found"));
		
		String url = transactionServiceBaseUrl + "/emi" + emiId;
		EMITransactionDTO[] transactions = restTemplate.getForObject(url,EMITransactionDTO[].class );
		
		int paidCount = 0;
		BigDecimal totalPaid = BigDecimal.ZERO;
		
		if(transactions != null) {
			paidCount = transactions.length;
			
			for(EMITransactionDTO trans : transactions) {
				if(trans.getAmountPaid() != null) {
				totalPaid = totalPaid.add(trans.getAmountPaid());
				}
			}
		}
		  int totalEmis = emi.getTotalEmis();
		  int pendingEmis = totalEmis - paidCount;
		  
		EMISummeryDTO summery = new EMISummeryDTO();
				summery.setEmiId(emiId);
		        summery.setTotalEmis(totalEmis);
		        summery.setPaidEmis(paidCount);
		        summery.setPendingEmis(pendingEmis);
		        summery.setRecoveredAmount(totalPaid);
		        summery.setTotalAount(emi.getTotalAmout());
		        return summery;
	}

}
