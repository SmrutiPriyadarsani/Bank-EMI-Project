package com.BankEMI.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class EMISummeryDTO {
	
	private Long emiId;
	private int totalEmis;
	private int paidEmis;
	private int pendingEmis;
	private BigDecimal recoveredAmount;
	private BigDecimal totalAount;
	
	
	public Long getEmiId() {
		return emiId;
	}
	public void setEmiId(Long emiId) {
		this.emiId = emiId;
	}
	public int getTotalEmis() {
		return totalEmis;
	}
	public void setTotalEmis(int totalEmis) {
		this.totalEmis = totalEmis;
	}
	public int getPaidEmis() {
		return paidEmis;
	}
	public void setPaidEmis(int paidEmis) {
		this.paidEmis = paidEmis;
	}
	public int getPendingEmis() {
		return pendingEmis;
	}
	public void setPendingEmis(int pendingEmis) {
		this.pendingEmis = pendingEmis;
	}
	public BigDecimal getRecoveredAmount() {
		return recoveredAmount;
	}
	public void setRecoveredAmount(BigDecimal recoveredAmount) {
		this.recoveredAmount = recoveredAmount;
	}
	public BigDecimal getTotalAount() {
		return totalAount;
	}
	public void setTotalAount(BigDecimal totalAount) {
		this.totalAount = totalAount;
	}
	
	
	
	
	

}
