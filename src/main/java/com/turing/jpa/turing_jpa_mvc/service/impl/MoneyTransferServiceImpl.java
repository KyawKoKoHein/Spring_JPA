package com.turing.jpa.turing_jpa_mvc.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.jpa.turing_jpa_mvc.dao.BankAccountDao;
import com.turing.jpa.turing_jpa_mvc.model.entity.BankAccount;
import com.turing.jpa.turing_jpa_mvc.service.MoneyTransferService;
import com.turing.jpa.turing_jpa_mvc.service.exception.FinancialException;

import jakarta.transaction.Transactional;

@Service
public class MoneyTransferServiceImpl implements MoneyTransferService {

	@Autowired
	BankAccountDao bankAccountDao;

	@Transactional(rollbackOn = {FinancialException.class})
	@Override
	public void sendMoney(Long fromAccount, Long toAccount, Integer amount) throws FinancialException, Exception {
		this.debit(fromAccount, amount);
		this.credit(toAccount, amount);
	}

	public void debit(Long fromAccount, Integer amount) throws Exception, FinancialException {

		Optional<BankAccount> result = this.bankAccountDao.findById(fromAccount);

		if (result.isPresent()) {

			BankAccount account = result.get();

			if (account.getBalance() >= amount) {
				
				account.setBalance(account.getBalance() - amount);
				this.bankAccountDao.save(account);
				
			} else {
				throw new FinancialException("Invalid debit amount");
			}
		} else {
			throw new Exception ("Invalid From account");
		}
	}

	public void credit(Long toAccount, Integer amount) throws Exception, FinancialException {
		
		Optional<BankAccount> result = this.bankAccountDao.findById(toAccount);
		
		if (result.isPresent()) {
			BankAccount account = result.get();

			if (amount > 0) {
				
				account.setBalance(account.getBalance() + amount);
				this.bankAccountDao.save(account);
				
			} else {
				throw new FinancialException("Invalid credit amount");
			}
		} else {
			throw new Exception("Invalid To account");
		}
	}

}
