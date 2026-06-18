package net.hackyourfuture.backend.week6.postify;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;

/**
 * Test configuration that provides a real PostgreSQL database using Testcontainers.
 * <p>
 * The {@link PostgreSQLContainer} bean will ensure that a Docker-based Postgres container is automatically started.
 * Then it will configure the DataSource to point to it via <code>@ServiceConnection</code>.
 * <p>
 * This allows integration tests to run against a real database without mocking repositories,
 * while keeping tests isolated and reproducible.
 * <p>
 * Usage requirements:
 * - Import the configuration in your test class: <code>@Import(TestContainersConfiguration.class) </code>.
 * - Make sure that the test class is starting Spring context <code>@SpringBootTest</code>.
 * - Provide your SQL script for the test data. Example: <code>@Sql(scripts = "classpath:lyrics-test-data.sql")</code>.
 *
 */
@TestConfiguration(proxyBeanMethods = false)
public class TestContainersConfiguration {

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgreSQLContainer() {
        return new PostgreSQLContainer("postgres:16-alpine");
    }
}
