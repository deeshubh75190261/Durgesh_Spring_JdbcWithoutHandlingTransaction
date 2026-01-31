package com.infotech.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.infotech.model.Account;


public class AccountRowMapperImpl implements RowMapper<Account> {

	public Account mapRow(ResultSet rs, int rowNum) throws SQLException {

		Account account = new Account();
		
		account.setAccountBalance(rs.getDouble(1));
		account.setAccountHolderName(rs.getString(2));
		account.setAccountNumber(rs.getLong(3));
		account.setAccountType(rs.getString(3));
		return account;
	}

}
