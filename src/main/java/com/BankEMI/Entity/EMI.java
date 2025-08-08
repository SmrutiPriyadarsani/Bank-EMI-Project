package com.BankEMI.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.*;

import com.BankEMI.Enum.EMIType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="emis")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EMI {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(name = "user_id", insertable = false, updatable = false)
	private Long userId;
	
	private Long debitAccountId;
	@Column(name = "credit_account_id")
	private Long creditAccountId;
	
	private BigDecimal totalAmout;
	private BigDecimal emiAmount;
	
	@Enumerated(EnumType.STRING)
	private EMIType emiType;
	
	@Column(nullable=false)
	private String userEmail;
	
	private int totalEmis;
	private LocalDate creditedDate;

	 @ManyToOne
	 @JoinColumn(name = "user_id", nullable = false)
	 private User users;
	 @OneToMany(mappedBy="emi" )
	 private List<EMITransaction> transactions;
	 @ManyToOne
	 @JoinColumn(name = "credit_account_id", insertable = false, updatable = false)
	 private Account creditAccount;
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public BigDecimal getTotalAmout() {
		return totalAmout;
	}

	public void setTotalAmout(BigDecimal totalAmout) {
		this.totalAmout = totalAmout;
	}

	public BigDecimal getEmiAmount() {
		return emiAmount;
	}

	public void setEmiAmount(BigDecimal emiAmount) {
		this.emiAmount = emiAmount;
	}

	public EMIType getEmiType() {
		return emiType;
	}

	public void setEmiType(EMIType emiType) {
		this.emiType = emiType;
	}
	
	public List<EMITransaction> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<EMITransaction> transactions) {
		this.transactions = transactions;
	}
	public User getUsers() {
		return users;
	}

	public void setUsers(User users) {
		this.users = users;
	}

	public Account getCreditAccount() {
		return creditAccount;
	}

	public void setCreditAccount(Account creditAccount) {
		this.creditAccount = creditAccount;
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
	
	
	
	
	
	
	

}
