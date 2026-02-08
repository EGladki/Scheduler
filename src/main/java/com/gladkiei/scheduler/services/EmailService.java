package com.gladkiei.scheduler.services;

import com.gladkiei.scheduler.api.client.InternalApiClient;
import com.gladkiei.scheduler.dtos.EmailDto;
import com.gladkiei.scheduler.dtos.EmailTaskTitleStatusReport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final InternalApiClient internalApiClient;

    private EmailDto formEmailDto() {
        List<EmailTaskTitleStatusReport> reports = internalApiClient.getEmailTaskTitleStatusReport();

        return null;

    }
}
