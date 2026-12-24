package com.api.base;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

import java.util.zip.DataFormatException;

@SpringBootApplication (exclude = {DataSourceAutoConfiguration.class}) //Ignorar base de datos para pruebas iniciales
public class BaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(BaseApplication.class, args);
	}

}
