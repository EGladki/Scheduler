package com.gladkiei.scheduler.dtos;

import com.gladkiei.scheduler.enums.TaskStatus;

public record EmailTaskTitleStatusReport(
        String email,
        String title,
        TaskStatus status
) {
}
