package com.swd392.swd_assignment;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the SWD392 – Baking Ingredients Online Shopping System backend.
 *
 * <p>Loads {@code .env} from the project root into System properties before the Spring
 * context starts, so {@code ${DB_URL}}, {@code ${DB_USERNAME}}, and {@code ${DB_PASSWORD}}
 * resolve correctly in {@code application.properties} without any IDE configuration.
 *
 * <p>In CI/CD environments the real OS environment variables take precedence and
 * the {@code .env} file can be absent (handled by {@code ignoreIfMissing()}).
 */
@SpringBootApplication
public class SwdAssignmentApplication {

    public static void main(String[] args) {
        loadDotenv();
        SpringApplication.run(SwdAssignmentApplication.class, args);
    }

    /**
     * Reads {@code .env} and sets each entry as a System property if neither
     * a System property nor an OS environment variable with the same key exists.
     * Silently skips if the file is absent or contains malformed lines.
     */
    static void loadDotenv() {
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .ignoreIfMalformed()
                .load();

        dotenv.entries().forEach(entry -> {
            if (System.getProperty(entry.getKey()) == null
                    && System.getenv(entry.getKey()) == null) {
                System.setProperty(entry.getKey(), entry.getValue());
            }
        });
    }
}
