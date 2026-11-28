package br.com.nicole.terceiro_projeto_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teste")
public class Teste {
	
	@GetMapping("/filho")
	public String olaMundo() {
		return "Ola mundo";
	}

}
