package com.BankEMI.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.BankEMI.Entity.Account;
import com.BankEMI.Entity.User;
import com.BankEMI.Enum.EMIType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EMIDTO {

	private Long id;
	private User users;
	private String userEmail;
	private Long debitAccountId;
	private Long creditAccountId;
	private BigDecimal totalAmount;
	private BigDecimal emiAmount;
	private EMIType emiType;
	private int totalEmis;
	private LocalDate creditedDate;
	private List<EMITransactionDTO>transacctions;

	
    
	
	
	public User getUsers() {
		return users;
	}
	public void setUsers(User users) {
		this.users = users;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	
	public EMIType getEmiType() {
		return emiType;
	}
	public void setEmiType(EMIType emiType) {
		this.emiType = emiType;
	}
	
	public Long getDebitAccountId() {
		return debitAccountId;
	}
	public void setDebitAccountId(Long debitAccountId) {
		this.debitAccountId = debitAccountId;
	}
	public Long getCreditAccountId() {
		return creditAccountId;
	}
	public void setCreditAccountId(Long creditAccountId) {
		this.creditAccountId = creditAccountId;
	}
	public BigDecimal getEmiAmount() {
		return emiAmount;
	}
	public void setEmiAmount(BigDecimal emiAmount) {
		this.emiAmount = emiAmount;
	}
	public int getTotalEmis() {
		return totalEmis;
	}
	public void setTotalEmis(int totalEmis) {
		this.totalEmis = totalEmis;
	}
	public LocalDate getCreditedDate() {
		return creditedDate;
	}
	public void setCreditedDate(LocalDate creditedDate) {
		this.creditedDate = creditedDate;
	}
	public List<EMITransactionDTO> getTransacctions() {
		return transacctions;
	}
	public void setTransacctions(List<EMITransactionDTO> transacctions) {
		this.transacctions = transacctions;
	}
	
	
	
	
	
	
	
	
}
