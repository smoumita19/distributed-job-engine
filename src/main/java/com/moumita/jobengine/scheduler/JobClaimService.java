package com.moumita.jobengine.scheduler;

import com.moumita.jobengine.repository.JobRepository;
import org.springframework.stereotype.Service;
import com.moumita.jobengine.repository.JobRepository;
import com.moumita.jobengine.entity.Job;
import com.moumita.jobengine.entity.JobStatus;
import org.springframework.transaction.annotation.Transactional;


import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Service
public class JavaClaimService {

    private static final Duration CLAIM_LEASE = Duration.ofSeconds(30);

    private final JobRepository jobRepository;

    public JavaClaimService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Transactional
    public List<Job> claimDueJobs(
            String schedulerId,
            int batchSize
    ) {
        Instant now = Instant.now();

        List<Job> jobs = jobRepository.findDueJobsForUpdate(now, batchSize);

        Instant claimExpiresAt = now.plus(CLAIM_LEASE);

        for (Job job : jobs) {
            job.claim(
                    schedulerId,
                    now,
                    claimExpiresAt
            );
        }

        return jobs;
    }
}
