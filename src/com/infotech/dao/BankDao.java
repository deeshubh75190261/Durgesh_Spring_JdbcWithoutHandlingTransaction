package com.infotech.dao;

import com.infotech.model.Account;

public interface BankDao {
	public abstract void withdraw(Account fromAccount, Account toAccount, Double amount);

	public abstract void deposite(Account fromAccount, Account toAccount, Double amount);
}
