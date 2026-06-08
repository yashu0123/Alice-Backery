package com.project.AliceAndBackery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AliceAndBackeryApplication implements CommandLineRunner {

    @Autowired
    CakeBacker cakeBacker;
	public static void main(String[] args) {
		SpringApplication.run(AliceAndBackeryApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        cakeBacker.bakeCake();
    }
}
