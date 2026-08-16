package com.moumita.jobengine.controller;

import com.moumita.jobengine.dto.CreateJobRequest;
import com.moumita.jobengine.dto.JobResponse;
import com.moumita.jobengine.service.JobService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.moumita.jobengine.scheduler.JobClaimService;

import java.util.UUID;



@RestController
@RequestMapping("/api/v1/jobs")
public class JobController {

    private final JobService jobService;
    private final JobClaimService jobClaimService;

    public JobController(JobService jobService,
                         JobClaimService jobClaimService) {
        this.jobService = jobService;
        this.jobClaimService = jobClaimService;
    }

    // 1. Create Job
    @PostMapping
    public ResponseEntity<JobResponse> createJob(
            @Valid @RequestBody CreateJobRequest request
            ) {

        JobResponse response = jobService.createJob(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // 2. Get Job
    @GetMapping("/{id}")
    public ResponseEntity<JobResponse> getJob(
            @PathVariable UUID id
    ) {
        JobResponse response = jobService.getJob(id);

        return ResponseEntity.ok(response);
    }

    // 3. Cancel
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<JobResponse> cancelJob(
            @PathVariable UUID id
    ) {
        JobResponse response = jobService.cancelJob(id);

        return ResponseEntity.ok(response);
    }

    // 4. Get all
    @GetMapping
    public ResponseEntity<Page<JobResponse>> getJobs(
            Pageable pageable
    ) {
        Page<JobResponse> response = jobService.getJobs(pageable);

        return ResponseEntity.ok(response);
    }



}
