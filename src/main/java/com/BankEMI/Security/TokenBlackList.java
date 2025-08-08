package com.BankEMI.Security;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class TokenBlackList {
	
	private final Set<String>blackList= ConcurrentHashMap.newKeySet();
     
	
	public void add(String token) {
		blackList.add(token);
	}
	
	public boolean isBlackListed(String token) {
		return blackList.contains(token);
	}
	
}
