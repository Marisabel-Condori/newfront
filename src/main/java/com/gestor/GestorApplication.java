package com.gestor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;

@SpringBootApplication
public class GestorApplication {

	public static void main(String[] args) {
        // FUERZA NLS A INGLÉS/EE.UU. para compatibilidad con Oracle
        Locale.setDefault(new Locale("en", "US"));
		SpringApplication.run(GestorApplication.class, args);
	}

}
