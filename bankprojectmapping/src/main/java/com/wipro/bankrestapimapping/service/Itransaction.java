package com.wipro.bankrestapimapping.service;

import java.util.List;

import com.wipro.bankrestapimapping.entity.transaction;

public interface Itransaction {
	
	public transaction addTransaction(transaction tns);
	
	public transaction updateTransaction(transaction tns);
	
	public transaction getByTid(Long tid);
	
	public void deleteByTid(Long tid);
	
	public List<transaction> getAllTransactions();

}
