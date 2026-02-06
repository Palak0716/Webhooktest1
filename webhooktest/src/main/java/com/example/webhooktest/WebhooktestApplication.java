package com.example.webhooktest;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class WebhooktestApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebhooktestApplication.class, args);
    }

    @Bean
    CommandLineRunner run() {
        return args -> {

            RestTemplate restTemplate = new RestTemplate();

            String generateUrl =
                    "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

            Map<String, String> generateBody = new HashMap<>();
            generateBody.put("name", "John Doe");
            generateBody.put("regNo", "REG12347");
            generateBody.put("email", "john@example.com");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String,String>> generateRequest =
                    new HttpEntity<>(generateBody, headers);

            ResponseEntity<Map> generateResponse =
                    restTemplate.postForEntity(generateUrl, generateRequest, Map.class);

            String webhook =
                    generateResponse.getBody().get("webhook").toString();

            String accessToken =
                    generateResponse.getBody().get("accessToken").toString();

            String finalQuery =
                    "SELECT department, COUNT(*) FROM employee GROUP BY department;";

            HttpHeaders submitHeaders = new HttpHeaders();
            submitHeaders.setContentType(MediaType.APPLICATION_JSON);
            submitHeaders.set("Authorization", accessToken);

            Map<String,String> submitBody = new HashMap<>();
            submitBody.put("finalQuery", finalQuery);

            HttpEntity<Map<String,String>> submitRequest =
                    new HttpEntity<>(submitBody, submitHeaders);

            restTemplate.postForEntity(webhook, submitRequest, String.class);

            System.out.println("✅ Test Submitted Successfully");
        };
    }
}
