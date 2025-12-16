package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootKafkaApplication2Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootKafkaApplication2Application.class, args);
		System.out.println("From main method in SpringBootKafkaApplication2Application class.");
	}

}
