package ru.netology.condapp;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.utility.DockerImageName;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DockerIntegrationTest {

    // два отдельных "образа" по условию задачи (ретегнутые)
    private static final DockerImageName DEV_IMG  = DockerImageName.parse("devapp:latest");
    private static final DockerImageName PROD_IMG = DockerImageName.parse("prodapp:latest");

    // контейнер для dev (8080 внутри)
    private static final GenericContainer<?> devApp = new GenericContainer<>(DEV_IMG)
            .withEnv("SERVER_PORT", "8080")
            .withEnv("NETOLOGY_PROFILE_DEV", "true")
            .withExposedPorts(8080)
            .waitingFor(Wait.forHttp("/profile").forPort(8080).forStatusCode(200));

    // контейнер для prod (8081 внутри)
    private static final GenericContainer<?> prodApp = new GenericContainer<>(PROD_IMG)
            .withEnv("SERVER_PORT", "8081")
            .withEnv("NETOLOGY_PROFILE_DEV", "false")
            .withExposedPorts(8081)
            .waitingFor(Wait.forHttp("/profile").forPort(8081).forStatusCode(200));

    @Autowired
    private TestRestTemplate restTemplate;

    @BeforeAll
    static void setUp() {
        devApp.start();
        prodApp.start();
    }

    @AfterAll
    static void tearDown() {
        prodApp.stop();
        devApp.stop();
    }

    @Test
    void devProfile_shouldReturnDev() {
        int port = devApp.getMappedPort(8080);
        ResponseEntity<String> response =
                restTemplate.getForEntity("http://localhost:" + port + "/profile", String.class);
        assertEquals("Current profile is dev", response.getBody());
    }

    @Test
    void prodProfile_shouldReturnProduction() {
        int port = prodApp.getMappedPort(8081);
        ResponseEntity<String> response =
                restTemplate.getForEntity("http://localhost:" + port + "/profile", String.class);
        assertEquals("Current profile is production", response.getBody());
    }
}