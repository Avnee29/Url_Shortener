package com.bdhruv.UShort;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class UShortApplication {

	public static void main(String[] args) {
		SpringApplication.run(UShortApplication.class, args);
	}

}
