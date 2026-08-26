package com.moumita.jobengine.worker;

import com.moumita.jobengine.entity.Job;
import com.moumita.jobengine.entity.JobStatus;
import com.moumita.jobengine.repository.JobRepository;
import com.moumita.jobengine.worker.JobStateService;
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

    private final JobStateService jobStateService;

    public JobExecutionService(
            JobRepository jobRepository,
            JobStateService jobStateService                   ) {
        this.jobRepository = jobRepository;
        this.jobStateService = jobStateService;
    }

    public void execute(UUID jobId) {

        jobStateService.markRunning(jobId);

        log.info("Executing job {}", jobId);

        //Temp TEST_JOB execution
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(
                    "Job execution interrrupted",
                    e
            );
        }

        jobStateService.markSuccess(jobId);

        log.info("Job {} completed successfully", jobId);

    }

}
