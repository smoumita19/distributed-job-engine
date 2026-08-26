package com.moumita.jobengine.entity;

import com.moumita.jobengine.exception.JobCannotBeCancelledException;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import tools.jackson.databind.JsonNode;

import java.time.Instant;
import java.util.UUID;


@Entity
@Table(name = "jobs")
public class Job {

    @Id
    private  UUID id;

    private String name;

    @Column(name = "job_type", nullable = false)
    private String jobType;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private JsonNode payload;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobStatus status;

    @Column(name = "scheduled_at", nullable = false)
    private Instant scheduledAt;

    @Column(name = "next_run_at", nullable = false)
    private Instant nextRunAt;

    @Column(name = "started_at")
    private Instant startedAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    @Column(name = "retry_count", nullable = false)
    private int retryCount;

    @Column(name = "max_retries", nullable = false)
    private int maxRetries;

    @Column(name = "execution_timeout_seconds", nullable = false)
    private int executionTimeoutSeconds;

    @Column(name = "claimed_by")
    private String claimedBy;

    @Column(name = "claimed_at")
    private Instant claimedAt;

    @Column(name = "claim_expires_at")
    private Instant claimExpiresAt;

    @Column(name = "last_error")
    private String lastError;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Job() {

    }

    public Job(
            UUID id,
            String name,
            String jobType,
            JsonNode payload,
            JobStatus status,
            Instant scheduledAt,
            Instant nextRunAt,
            int maxRetries,
            int executionTimeoutSeconds
    ) {
        this.id = id;
        this.name = name;
        this.jobType = jobType;
        this.payload = payload;
        this.status = status;
        this.scheduledAt = scheduledAt;
        this.nextRunAt = nextRunAt;
        this.retryCount = 0;
        this.maxRetries = maxRetries;
        this.executionTimeoutSeconds = executionTimeoutSeconds;
    }

    // Getters

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getJobType() {
        return jobType;
    }

    public JsonNode getPayload() {
        return payload;
    }

    public JobStatus getStatus() {
        return status;
    }

    public Instant getScheduledAt() {
        return scheduledAt;
    }

    public Instant getNextRunAt() {
        return nextRunAt;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public int getMaxRetries() {
        return maxRetries;
    }

    public int getExecutionTimeoutSeconds() {
        return executionTimeoutSeconds;
    }

    public String getClaimedBy() {
        return claimedBy;
    }

    public Instant getClaimedAt() {
        return claimedAt;
    }

    public Instant getClaimExpiresAt() {
        return claimExpiresAt;
    }

    public String getLastError() {
        return lastError;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public void cancel() {
        if (this.status == JobStatus.SUCCESS
        || this.status == JobStatus.FAILED
        || this.status == JobStatus.CANCELLED) {
            throw new JobCannotBeCancelledException(
                    "Job cannot be cancelled from status: " + this.status
            );
        }

        this.status = JobStatus.CANCELLED;
    }

    public void claim(
            String schedulerId,
            Instant claimedAt,
            Instant claimExpiresAt
    ) {
        if (this.status != JobStatus.SCHEDULED) {
            throw new IllegalStateException(
                    "Only SCHEDULED jobs can be claimed. Current status: "
                    + this.status
            );
        }

        this.status = JobStatus.QUEUED;
        this.claimedBy = schedulerId;
        this.claimedAt = claimedAt;
        this.claimExpiresAt = claimExpiresAt;
    }

    public void markRunning() {

        if (this.status != JobStatus.QUEUED) {
            throw new IllegalStateException(
                    "Job cannot start from status: " + this.status
            );
        }

        this.status = JobStatus.RUNNING;
        this.startedAt = Instant.now();
    }

    public void markSuccess() {

        if (this.status != JobStatus.RUNNING) {
            throw new IllegalStateException(
                    "Job cannot succed from status: " + this.status
            );
        }

        this.status = JobStatus.SUCCESS;
        this.completedAt = Instant.now();

        this.claimedBy = null;
        this.claimedAt = null;
        this.claimExpiresAt = null;
    }
}
