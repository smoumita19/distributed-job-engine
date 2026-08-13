package com.moumita.jobengine.service;

import com.moumita.jobengine.dto.CreateJobRequest;
import com.moumita.jobengine.dto.JobResponse;
import com.moumita.jobengine.entity.Job;
import com.moumita.jobengine.entity.JobStatus;
import com.moumita.jobengine.exception.JobNotFoundException;
import com.moumita.jobengine.repository.JobRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.UUID;

@Service
public class JobService {

    private static final int DEFAULT_MAX_RETRIES = 3;
    private static final int DEFAULT_EXECUTION_TIMEOUT_SECONDS = 300;

    private final JobRepository jobRepository;
    private final ObjectMapper objectMapper;

    public JobService(
            JobRepository jobRepository,
            ObjectMapper objectMapper
    ) {
        this.jobRepository = jobRepository;
        this.objectMapper = objectMapper;
    }

    public JobResponse createJob(CreateJobRequest request) {

        int maxRetries = request.getMaxRetries() != null
                ? request.getMaxRetries()
                : DEFAULT_MAX_RETRIES;

        int executionTimeoutSeconds =
                request.getExecutionTimeoutSeconds() != null
                ? request.getExecutionTimeoutSeconds()
                : DEFAULT_EXECUTION_TIMEOUT_SECONDS;


        Job job = new Job(
                UUID.randomUUID(),
                request.getName(),
                request.getJobType(),
                request.getPayload(),
                JobStatus.SCHEDULED,
                request.getScheduledAt(),
                request.getScheduledAt(),
                maxRetries,
                executionTimeoutSeconds
        );

        Job savedJob = jobRepository.save(job);

        return toResponse(savedJob);

    }

    private JobResponse toResponse(Job job) {

        return new JobResponse(
                job.getId(),
                job.getName(),
                job.getJobType(),
                job.getPayload(),
                job.getStatus(),
                job.getScheduledAt(),
                job.getNextRunAt(),
                job.getRetryCount(),
                job.getMaxRetries(),
                job.getExecutionTimeoutSeconds(),
                job.getCreatedAt()
        );

    }

    // Get job
    public JobResponse getJob(UUID id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        return  toResponse(job);
    }

    // Cancel a job
    public JobResponse cancelJob(UUID id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException(id));

        job.cancel();

        Job savedJob = jobRepository.save(job);

        return toResponse(savedJob);

    }


    // Get jobs paginated
    public Page<JobResponse> getJobs(Pageable pageable) {

        return jobRepository
                .findAll(pageable)
                .map(this::toResponse);

    }


}
