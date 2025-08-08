package com.BankEMI.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BankEMI.Entity.EMITransaction;

@Repository
public interface EMITransactionRepository extends JpaRepository<EMITransaction,Long>{
	List<EMITransaction>findByEmiId(Long emiId);
	List<EMITransaction>findByPayerUserId(Long userId);

}
