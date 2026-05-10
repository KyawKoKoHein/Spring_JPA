package com.turing.jpa.turing_jpa_mvc.service;

import com.turing.jpa.turing_jpa_mvc.service.exception.FinancialException;

public interface MoneyTransferService {

	void sendMoney(Long fromAccount, Long toAccount, Integer amount) throws FinancialException, Exception;
}
