package com.moumita.jobengine.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.JsonNode;


import java.time.Instant;

public class CreateJobRequest {

    private String name;

    @NotBlank
    private String jobType;

    @NotNull
    private JsonNode payload;

    @NotNull
    private Instant scheduledAt;

    @Min(0)
    private Integer maxRetries;

    @Min(1)
    private Integer executionTimeoutSeconds;

    public String getName() {
        return name;
    }

    public String getJobType() {
        return jobType;
    }

    public JsonNode getPayload() {
        return payload;
    }

    public Instant getScheduledAt() {
        return scheduledAt;
    }

    public Integer getMaxRetries() {
        return maxRetries;
    }

    public Integer getExecutionTimeoutSeconds() {
        return executionTimeoutSeconds;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public void setPayload(JsonNode payload) {
        this.payload = payload;
    }

    public void setScheduledAt(Instant scheduledAt) {
        this.scheduledAt = scheduledAt;
    }

    public void setMaxRetries(Integer maxRetries) {
        this.maxRetries = maxRetries;
    }

    public void setExecutionTimeoutSeconds(Integer executionTimeoutSeconds) {
        this.executionTimeoutSeconds = executionTimeoutSeconds;
    }
}
