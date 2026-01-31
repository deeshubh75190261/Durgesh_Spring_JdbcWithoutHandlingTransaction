package com.infotech.service;

import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import com.infotech.dao.BankDao;
import com.infotech.model.Account;

public class BankServiceImpl implements BankService {

	private BankDao bankDao;
	private TransactionTemplate transactionTemplate;

	public TransactionTemplate getTransactionTemplate() {
		return transactionTemplate;
	}

	public void setTransactionTemplate(TransactionTemplate transactionTemplate) {
		this.transactionTemplate = transactionTemplate;
	}

	public void setBankDao(BankDao bankDao) {
		this.bankDao = bankDao;
	}

	public BankDao getBankDao() {
		return bankDao;
	}

	@Override
	public void transferFund(Account fromAccount, Account toAccount, Double amount) {
		this.transactionTemplate.execute(new TransactionCallback<Void>() {

			@Override
			public Void doInTransaction(TransactionStatus status) {

				bankDao.deposite(fromAccount, toAccount, amount);
				bankDao.withdraw(fromAccount, toAccount, amount);
				return null;
			}
		});
	}

//	@Override
//	public void transferFund(Account fromAccount, Account toAccount, Double amount) {
//
//		bankDao.deposite(fromAccount, toAccount, amount);
//		bankDao.withdraw(fromAccount, toAccount, amount);
//
//	}

}
