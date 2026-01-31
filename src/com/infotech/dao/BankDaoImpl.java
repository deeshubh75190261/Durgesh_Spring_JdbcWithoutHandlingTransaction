package com.infotech.dao;

import org.springframework.jdbc.core.JdbcTemplate;

import com.infotech.model.Account;

public class BankDaoImpl implements BankDao {

	private JdbcTemplate jdbcTemplate;

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	@Override
	public void withdraw(Account fromAccount, Account toAccount, Double amount) {

		Account accountFromDb = getAccountFromDb(fromAccount.getAccountNumber());

		Double accountBalance = accountFromDb.getAccountBalance() - amount;

		String query = "Update icici_bank set accountBalance=? where accountNumber=?";
		int update = getJdbcTemplate().update(query, accountBalance, fromAccount.getAccountNumber());

		if (update > 0) {
			System.out.println("Amount Rs : " + amount + " is transffered from Account No "
					+ fromAccount.getAccountNumber() + "  to Account No " + toAccount.getAccountNumber());
		}

	}

	@Override
	public void deposite(Account fromAccount, Account toAccount, Double amount) {

		Account accountFromDb = getAccountFromDb(toAccount.getAccountNumber());

		Double accountBalance = accountFromDb.getAccountBalance() + amount;

		String query = "Update icici_bank set accountBalance=? where accountNumber=?";
		int update = getJdbcTemplate().update(query, accountBalance, toAccount.getAccountNumber());

		if (update > 0) {
			System.out.println("Amount Rs : " + amount + " is deposite in Account No " + toAccount.getAccountNumber());
		}

	}

	private Account getAccountFromDb(Long accountNumber) {

		String query = "Select * from icici_bank where accountNumber=?";

		Account account = getJdbcTemplate().queryForObject(query, new AccountRowMapperImpl(), accountNumber);
		return account;
	}
}
