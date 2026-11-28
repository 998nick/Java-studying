package br.com.nicole.terceiro_projeto_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.nicole.terceiro_projeto_api.entity.EmployeeData;

@RestController
@RequestMapping("/tax")
public class EmployeeTaxSalary {
	
	@GetMapping("/data")
    public EmployeeData getEx1(@RequestParam String name, @RequestParam double salary, @RequestParam double tax, @RequestParam double percentual) {
		
        return new EmployeeData(name, salary, tax, percentual);
		
    }

}
