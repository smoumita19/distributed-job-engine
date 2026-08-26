package com.moumita.jobengine.worker;

import com.moumita.jobengine.entity.Job;
import com.moumita.jobengine.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class JobStateService {

    private final JobRepository jobRepository;

    public JobStateService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Transactional
    public void markRunning(UUID jobId) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Job not found: " + jobId
                        ));

        job.markRunning();
    }

    @Transactional
    public void markSuccess(UUID jobId) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Job not found: " + jobId
                        ));

        job.markSuccess();
    }

}
