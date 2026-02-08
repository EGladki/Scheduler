package com.gladkiei.scheduler.api.client;

import com.gladkiei.scheduler.dtos.EmailTaskTitleStatusReport;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class InternalApiClient implements CommandLineRunner {

    private final String baseUrl = "http://localhost:8080/internal/tasks";
    private final String headerName = "INTERNAL_API_KEY";

    @Value("${internal.api.key}")
    private String apiKey;

    public List<EmailTaskTitleStatusReport> getEmailTaskTitleStatusReport() {
        WebClient client = WebClient.builder().defaultHeader(headerName, apiKey).baseUrl(baseUrl).build();
        List<EmailTaskTitleStatusReport> response = client.get()
                .retrieve()
                .bodyToFlux(EmailTaskTitleStatusReport.class)
                .collectList()
                .block();

        log.info("Email task title status report: {}", response);
        return response;
    }

    @Override
    public void run(String... args) throws Exception {
        getEmailTaskTitleStatusReport();
    }
}
