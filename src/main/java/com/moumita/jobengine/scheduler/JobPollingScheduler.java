package com.moumita.jobengine.scheduler;

import com.moumita.jobengine.worker.JobExecutor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.moumita.jobengine.scheduler.JobClaimService;
import com.moumita.jobengine.entity.Job;
import com.moumita.jobengine.worker.JobExecutor;


import java.util.UUID;
import java.util.List;


@Component
public class JobPollingScheduler {

    private static final int BATCH_SIZE = 10;

    private final JobClaimService jobChaimService;

    private final String schedulerId = "scheduler-" + UUID.randomUUID();

    private final JobExecutor jobExecutor;

    private static final Logger log = LoggerFactory.getLogger(JobPollingScheduler.class);

    public JobPollingScheduler(JobClaimService jobChaimService,
                               JobExecutor jobExecutor) {
        this.jobChaimService = jobChaimService;
        this.jobExecutor = jobExecutor;
    }

    @Scheduled(fixedDelayString = "${job.scheduler.poll-interval-ms:5000}")
    public void poll() {

        List<Job> claimedJobs = jobChaimService.claimDueJobs(schedulerId, BATCH_SIZE);

        if (claimedJobs.isEmpty()) {
            return;
        }

        //System.out.println(schedulerId + " claimed " + claimedJobs.size() + " jobs");

        log.info(
                "Scheduler {} claimed {} jobs",
                schedulerId,
                claimedJobs.size()
        );

        for (Job job : claimedJobs) {
            jobExecutor.submit(job.getId());
        }
    }
}
