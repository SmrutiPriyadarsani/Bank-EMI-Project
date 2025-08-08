package com.BankEMI.Entity;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String accountNumber;
	private BigDecimal balancle;
	@Column(name = "user_id",insertable = false, updatable = false)
	private Long userId;
	@OneToMany(mappedBy = "creditAccount")
	private List<EMI> creditedEmis;
	 @ManyToOne
	 @JoinColumn(name = "bank_id") 
	 private Bank bank;
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "user_id",  nullable = false)
	 private User users; 
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public BigDecimal getBalancle() {
		return balancle;
	}

	public void setBalancle(BigDecimal balancle) {
		this.balancle = balancle;
	}

	
	public User getUser() {
		return users;
	}

	public void setUser(User users) {
		this.users = users;
	}

	public Bank getBank() {
		return bank;
	}

	public void setBank(Bank bank) {
		this.bank = bank;
	}

	public List<EMI> getCreditedEmis() {
		return creditedEmis;
	}

	public void setCreditedEmis(List<EMI> creditedEmis) {
		this.creditedEmis = creditedEmis;
	}

	

	public User getUsers() {
		return users;
	}

	public void setUsers(User users) {
		this.users = users;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	
	
	
	
	
	

}
