package com.comics.comic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ComicApplication {

	public static void main(String[] args) {
		SpringApplication.run(ComicApplication.class, args);
	}

}

spring.application.name=comic-busqueda-avanzada 
server.port=8082
spring.datasource.url=jdbc:sqlserver://localhost:1433/products_db?useSSL=false&allowPublicKeyRetrieval=true&serve
rTimezone=America/Santiago 
spring.datasource.username=sa
spring.datasource.password=TuContraseña123
spring.jpa.hibernate.ddl-auto=update 
spring.jpa.show-sql=true 
spring.jpa.properties.hibernate.format_sql=true