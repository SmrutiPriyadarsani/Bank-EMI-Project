package com.BankEMI.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BankEMI.Entity.Bank;

@Repository
public interface BankRepository extends JpaRepository<Bank,Long> {
	Optional<Bank>findByBankCode(String bankCode);

}
