package com.moumita.jobengine.worker;

import com.moumita.jobengine.entity.Job;
import com.moumita.jobengine.entity.JobStatus;
import com.moumita.jobengine.repository.JobRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class JobExecutionService {

    private static final Logger log =
            LoggerFactory.getLogger(JobExecutionService.class);

    private final JobRepository jobRepository;

    public JobExecutionService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Transactional
    public void execute(UUID jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Claimed job not found: " + jobId
                        ));

        if (job.getStatus() != JobStatus.QUEUED) {
            log.warn(
                    "Skipping job {} because status is {}",
                    jobId,
                    job.getStatus()
            );
            return;
        }

        log.info(
                "Executing job {} of type {}",
                job.getId(),
                job.getJobType());

        // Actual execution comes next;
    }

}
