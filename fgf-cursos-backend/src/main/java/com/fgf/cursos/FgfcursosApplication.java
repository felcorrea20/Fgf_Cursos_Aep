package com.fgf.cursos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FgfcursosApplication {

	public static void main(String[] args) {
		SpringApplication.run(FgfcursosApplication.class, args);
		System.out.println("FGF Cursos API rodando em http://localhost:8080");
	}

}