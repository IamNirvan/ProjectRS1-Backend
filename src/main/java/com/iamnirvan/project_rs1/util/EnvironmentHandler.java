package com.iamnirvan.project_rs1.util;

import io.github.cdimascio.dotenv.Dotenv;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class EnvironmentHandler {
    public static void loadEnvironmentVariables() {
        final Dotenv dotenv = Dotenv.configure().load();
        dotenv.entries().forEach((entry) -> {
            System.setProperty(entry.getKey(), entry.getValue());
        });

        log.debug("Loaded environment variables");
    }
}
