package com.turing.jpa.turing_jpa_mvc.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MoneyTransferServiceTest {
	
	@Autowired
	MoneyTransferService transferService;

	@Test
	public void transferTest() {
		try {
			this.transferService.sendMoney(1L, 3L, 150);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
