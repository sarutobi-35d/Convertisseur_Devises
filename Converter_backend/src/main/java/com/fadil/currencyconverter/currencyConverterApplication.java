package com.fadil.currencyconverter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class currencyConverterApplication {

	public static void main(String[] args) {
		SpringApplication.run(currencyConverterApplication.class, args);
	}

}
