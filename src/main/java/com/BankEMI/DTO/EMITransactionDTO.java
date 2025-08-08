package com.BankEMI.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.BankEMI.Entity.EMI;
import com.BankEMI.Enum.EMIStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EMITransactionDTO {
	
	
	
	private Long payerUserId;
	private Long debitAccountId;
	private Long creditAccountId;
	private EMI emi;
	private LocalDateTime paidAt;
	private BigDecimal amountPaid;
	private String remark;
	private EMIStatus emiStatus;
	
	
	
	public EMI getEmi() {
		return emi;
	}
	public void setEmi(EMI emi) {
		this.emi = emi;
	}
	public Long getPayerUserId() {
		return payerUserId;
	}
	public void setPayerUserId(Long payerUserId) {
		this.payerUserId = payerUserId;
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
	public LocalDateTime getPaidAt() {
		return paidAt;
	}
	public void setPaidAt(LocalDateTime paidAt) {
		this.paidAt = paidAt;
	}
	public BigDecimal getAmountPaid() {
		return amountPaid;
	}
	public void setAmountPaid(BigDecimal amountPaid) {
		this.amountPaid = amountPaid;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public EMIStatus getEmiStatus() {
		return emiStatus;
	}
	public void setEmiStatus(EMIStatus emiStatus) {
		this.emiStatus = emiStatus;
	}
	
	

}
