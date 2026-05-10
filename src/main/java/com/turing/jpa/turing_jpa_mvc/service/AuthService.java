package com.turing.jpa.turing_jpa_mvc.service;

import com.turing.jpa.turing_jpa_mvc.dto.UserDto;

public interface AuthService {

	public void register(UserDto userDto) throws Exception;
	public String login(UserDto userDto);
}
