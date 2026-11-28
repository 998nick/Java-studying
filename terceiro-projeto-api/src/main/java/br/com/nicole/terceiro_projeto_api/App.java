package br.com.nicole.terceiro_projeto_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Configurar spring boot no projeto maven
 * Inserir a dependencia web do spring boot
 * Ajustar a classe main para ser o start do spring boot
 * Criar um package com as controllers do spring boot
 * Criar um endpoint com a anotacao RestController
 * Criar a pasta resources
 * Atualizar os teste unitario
 */
@SpringBootApplication
public class App 
{
    public static void main( String[] args )
    {
    	SpringApplication.run(App.class, args);

    }
}
