package com.swd392.swd_assignment;

import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration smoke-test that verifies a live Supabase PostgreSQL connection.
 *
 * <p>Tagged as {@code "integration"} so it can be excluded in environments
 * without Supabase credentials:
 * <pre>
 *   ./mvnw test -Dgroups='!integration'
 * </pre>
 *
 * <p>Loads {@code .env} from the project root so no IDE configuration is needed
 * for local development.
 */
@Tag("integration")
@SpringBootTest
class DatabaseConnectivityTest {

    static {
        // Load .env before @SpringBootTest initialises the Spring context.
        // Mirrors the same approach used in SwdAssignmentApplication.loadDotenv().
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

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void selectOne_shouldReturnOne() {
        Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        assertThat(result).isEqualTo(1);
    }
}
