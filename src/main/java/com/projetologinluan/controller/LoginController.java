package com.projetologinluan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetologinluan.entities.Login;
import com.projetologinluan.service.LoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class LoginController {

	@Autowired
	private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Login> buscarLoginPorId(@PathVariable Long id) {
        Login login = loginService.buscarLoginsPorId(id);
        if (login != null) {
            return ResponseEntity.ok(login);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<Login>> buscarTodosLogins() {
        List<Login> logins = loginService.buscarTodosLogins();
        return ResponseEntity.ok(logins);
    }

    @PostMapping("/register")
    public ResponseEntity<Login> salvarLogin(@RequestBody @Valid Login login) {
        Login novoLogin = loginService.salvarLogins(login);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoLogin);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Login> atualizarLogin(@PathVariable Long id, @RequestBody @Valid Login login) {
        Login loginAtualizado = loginService.atualizarLogin(id, login);
        if (loginAtualizado != null) {
            return ResponseEntity.ok(loginAtualizado);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLogin(@PathVariable Long id) {
        boolean deletado = loginService.apagarLogin(id);
        if (deletado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping("/auth")
    public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails){
    	Login authenticatedUser = loginService.authenticate(loginDetails.getUsername(), loginDetails.getPassword());
    	
    	if (authenticatedUser != null) {
    		authenticatedUser.setPassword(null);
    		return ResponseEntity.ok(authenticatedUser);
    	}
    	return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
	
}
