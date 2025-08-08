package com.BankEMI.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BankEMI.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
	
	Optional<User>findByUserEmail(String UserEmail);
	Optional<User>findByUserName(String userName);

}
