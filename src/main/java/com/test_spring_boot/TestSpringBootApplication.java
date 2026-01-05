package com.test_spring_boot;

import com.test_spring_boot.model.Todo;
import com.test_spring_boot.respository.TodoRespository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TestSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestSpringBootApplication.class, args);
	}

	@Autowired
	private TodoRespository todoRespository;
}
