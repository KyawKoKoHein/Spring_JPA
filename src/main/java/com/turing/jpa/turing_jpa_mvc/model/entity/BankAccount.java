package com.turing.jpa.turing_jpa_mvc.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

@Data
@Entity
@Slf4j
@EqualsAndHashCode(callSuper = true)
public class BankAccount extends BaseEntity {

	@Column
	private String accountName;
	
	@Column
	private Long balance;

}
