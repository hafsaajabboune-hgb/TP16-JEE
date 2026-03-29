package com.monitoring.custom.observabilitylab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ObservabilityLabApplication {

	public static void main(String[] args) {
		SpringApplication.run(ObservabilityLabApplication.class, args);
		System.out.println("=========================================");
		System.out.println("Application demarree sur http://localhost:8084");
		System.out.println("Actuator: http://localhost:8084/actuator");
		System.out.println("Prometheus: http://localhost:8084/actuator/prometheus");
		System.out.println("=========================================");
	}
}