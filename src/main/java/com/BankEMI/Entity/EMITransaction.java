package com.BankEMI.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.*;

import com.BankEMI.Enum.EMIStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="emiTransactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EMITransaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	private Long payerUserId;
	private Long debitAccountId;
	private Long creditAccountId;
	
	@Enumerated(EnumType.STRING)
	private EMIStatus emiStatus;
	
	private LocalDateTime paidAt;
	private BigDecimal amountPaid;
	private String remark;
	
	 @ManyToOne
	 @JoinColumn(name = "emi_id")
	 private EMI emi;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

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
