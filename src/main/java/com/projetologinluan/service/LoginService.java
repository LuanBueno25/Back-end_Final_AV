package com.projetologinluan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetologinluan.entities.Login;
import com.projetologinluan.repository.LoginRepository;

@Service
public class LoginService {

	final private LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}

	public List<Login> buscarTodosLogins() {
		return loginRepository.findAll();
	}

	public Login buscarLoginsPorId(Long id) {
		Optional<Login> login = loginRepository.findById(id);
		return login.orElse(null);
	}

	public Login salvarLogins(Login atLogin) {
		return loginRepository.save(atLogin);
	}

	public Login atualizarLogin(Long id, Login alterarU) {
		Optional<Login> existeLogin = loginRepository.findById(id);
		if (existeLogin.isPresent()) {
			Login login = existeLogin.get();
			BeanUtils.copyProperties(alterarU, login, "id");
			return loginRepository.save(login);
		}
		return null;
	}

	public Boolean apagarLogin(Long id) {
		Optional<Login> exeLogin = loginRepository.findById(id);
		if (exeLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;
	}

	public Login authenticate(String username, String password) {
		Login user = loginRepository.findByUsername(username);
		
		if (user != null && user.getPassword().equals(password)) {
			return user;
		}
		return null;	
	}
}
