package br.edu.ifgoiano.academico.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * API Gateway do Sistema Acadêmico Distribuído.
 *
 * Responsabilidades:
 * - Ponto único de entrada: roteia para os microsserviços via Eureka (lb://).
 * - Documentação centralizada: agrega o Swagger/OpenAPI de todos os serviços
 *   numa única Swagger UI (http://localhost:8080/swagger-ui.html).
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}
