package com.iamnirvan.project_rs1;

import com.iamnirvan.project_rs1.util.EnvironmentHandler;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Log4j2
public class Main {

    public static void main(String[] args) {
        EnvironmentHandler.loadEnvironmentVariables();

        SpringApplication.run(Main.class, args);
        log.debug("Application started 🚀");
    }
}
