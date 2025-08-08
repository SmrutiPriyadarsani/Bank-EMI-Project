package com.BankEMI.Entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import com.BankEMI.Enum.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	
	private String userName;
	@Column(unique = true)
	private String userEmail;
	private String password;
	
	@Enumerated(EnumType.STRING)
	private Role role;
	
	@OneToMany(mappedBy = "users",cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Account> accounts;
	@OneToMany(mappedBy = "users")
	private List<EMI> emis = new ArrayList<>();
	@ManyToOne
    @JoinColumn(name = "bank_id")
    private Bank bank;
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Bank getBank() {
		return bank;
	}

	public void setBank(Bank bank) {
		this.bank = bank;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public List<Account> getAccounts() {
		return accounts;
	}

	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}

	public List<EMI> getEmis() {
		return emis;
	}

	public void setEmis(List<EMI> emis) {
		this.emis = emis;
	}
	
	
     
	
	
	
	

}
