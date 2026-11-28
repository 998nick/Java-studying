package br.com.nicole.terceiro_projeto_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.nicole.terceiro_projeto_api.entity.DadoSaida;

@RestController
@RequestMapping("/")
public class ExercicioLoop {
	
	@GetMapping("/ex1")
    public DadoSaida getEx1(@RequestParam String param1, @RequestParam String param2) {
		
		Integer numero1 = Integer.parseInt(param1);
		Integer numero2 = Integer.parseInt(param2);
        return new DadoSaida("REsultado ex1 sucesso. Entrada: "+param1+"0000"+param2);
    }

	@GetMapping("/ex2")
    public DadoSaida getEx2(@RequestParam String param1, @RequestParam String param2) {
		
		Integer numero1 = Integer.parseInt(param1);
		Integer numero2 = Integer.parseInt(param2);
        return new DadoSaida("REsultado ex1 sucesso. Entrada: "+param1+"0000"+param2);
    }

}
