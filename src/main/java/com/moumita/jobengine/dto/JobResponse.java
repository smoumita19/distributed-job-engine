package com.moumita.jobengine.dto;

import com.moumita.jobengine.entity.JobStatus;
import tools.jackson.databind.JsonNode;

import java.time.Instant;
import java.util.UUID;

public record JobResponse (

    UUID id,
    String name,
    String jobType,
    JsonNode payload,
    JobStatus stats,
    Instant scheduledAt,
    Instant nextRunAt,
    int retryCount,
    int maxRetries,
    int executionTimeoutSeconds,
    Instant createdAt
) {

}
