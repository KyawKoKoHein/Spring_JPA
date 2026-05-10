package com.turing.jpa.turing_jpa_mvc.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import com.turing.jpa.turing_jpa_mvc.dao.UserRepository;
import com.turing.jpa.turing_jpa_mvc.dto.UserDto;
import com.turing.jpa.turing_jpa_mvc.model.entity.Role;
import com.turing.jpa.turing_jpa_mvc.model.entity.User;
import com.turing.jpa.turing_jpa_mvc.security.JwtService;
import com.turing.jpa.turing_jpa_mvc.service.AuthService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

	@Autowired
	SecurityUtil securityUtil;

	@Autowired
	UserRepository userRepository;

	@Autowired
	AuthenticationManager authenticationManager;

	@Autowired
	JwtService jwtService;

	@Transactional
	@Override
	public void register(UserDto userDto) throws Exception {
		User existingUser = this.userRepository.findByUsername(userDto.getUsername());

		if (existingUser != null) {
			throw new Exception("User is already registered");
		} else {
			log.info("user Dto => " + userDto);
			User user = new User();
			user.setUsername(userDto.getUsername());
			user.setPassword(securityUtil.getHash(userDto.getPassword()));

			Role role1 = new Role();
			role1.setRole("ROLE_USER");
			user.getRoles().add(role1);

			log.info("UserData => " + user);
			this.userRepository.save(user);

			userDto.setPassword(user.getPassword());
		}

	}

	@Override
	public String login(UserDto userDto) {
		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(userDto.getUsername(), userDto.getPassword()));
		User u = userRepository.findByUsername(userDto.getUsername());
		return jwtService.generateToken(u);
	}

}
